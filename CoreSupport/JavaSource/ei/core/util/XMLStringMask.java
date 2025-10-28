package ei.core.util;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathFactory;

import org.apache.xml.serialize.OutputFormat;
import org.apache.xml.serialize.XMLSerializer;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

import commonj.sdo.DataObject;

/**
 * @author P6238D3
 * @since 5/18/2012
 * 
 * This is a utility class which can be used to mask XML data, in String format.
 */
public class XMLStringMask {

    public static final String MASKING_CHAR = "1";
	Document xmldoc;

	public static String mask(String plainXMLString, ArrayList<String> stringXMLTags, String maskingChar){
		if(stringXMLTags.size() == 0){
			// no masking
			return plainXMLString;
		}
		//Use a static method to spawn off a new instance so we don't clobber any other parsing that may be occurring.
		XMLStringMask newInstance = new XMLStringMask();
		return newInstance.xmlParse(plainXMLString, stringXMLTags, maskingChar);
	}
	
	public static String maskAsString(String plainXMLString, ArrayList<String> stringXMLTags, String maskingChar){
		if(stringXMLTags.size() == 0){
			// no masking
			return plainXMLString;
		}
		//Use a static method to spawn off a new instance so we don't clobber any other parsing that may be occurring.
		XMLStringMask newInstance = new XMLStringMask();
		return newInstance.xmlParseAsString(plainXMLString, stringXMLTags, maskingChar);
	}
	
	public static String mask(String plainXMLString, String[] stringXMLTags, String maskingChar){
		return XMLStringMask.mask(plainXMLString, new ArrayList<String>(Arrays.asList(stringXMLTags)) , maskingChar);
	}
	
	static public String dataObjectToMaskedString(DataObject dataObject, String[] mask_XPaths) {
		String sdoString = new String();
		try {
			//convert SDO to String
			sdoString = StringConversions.dataObjectToString(dataObject);
			//Mask the String
			sdoString = XMLStringMask.mask(sdoString, mask_XPaths, MASKING_CHAR);
		} catch (Exception ex) {
			sdoString = "Could not mask the Data Object.";
		}
		return sdoString;
	}
		
	private String xmlParseAsString(String plainXMLString, ArrayList<String> stringXMLTags, String maskingChar){
		try{
			String maskedString = plainXMLString;
			StringBuffer sb = new StringBuffer(maskedString.length());
			for(int x=0; x<stringXMLTags.size(); x++){
				String xPathTags[] = stringXMLTags.get(x).split("/");
				String item = xPathTags[xPathTags.length-1];
				Pattern pattern = Pattern.compile("(<:?" + item + ">)([^<]*)(</" + item + ">)");
				Matcher matcher = pattern.matcher(maskedString);
				while(matcher.find()) {
				    String result =  matcher.group(2);
				    Pattern pattern2 = Pattern.compile(".");
				    Matcher matcher2 = pattern2.matcher(result);
				    result = matcher.group(1) + matcher2.replaceAll(maskingChar) + matcher.group(3);
				    matcher.appendReplacement(sb, Matcher.quoteReplacement(result));
				}
				matcher.appendTail(sb);
				maskedString = sb.toString();
				sb = new StringBuffer(maskedString.length());
			}
			return maskedString;
		} catch (Exception e){
			return e.getMessage();
		}
	}
	
	private void maskNode(NodeList nodeList, String maskingChar){
		String nodeValue = nodeList.item(0).getNodeValue();
		Pattern pattern = Pattern.compile("[^-]");
		Matcher matcher = pattern.matcher(nodeValue);
		String maskedValue = matcher.replaceAll(maskingChar);
		nodeList.item(0).setNodeValue(maskedValue);	  		
	}
	
	private String xmlParse(String plainXMLString, ArrayList<String> stringXMLTags, String maskingChar){
		try{
			Pattern pattern = Pattern.compile("(</*)[0-9a-zA-Z]+:");
			Matcher matcher = pattern.matcher(plainXMLString);
			String enclosedXMLString = matcher.replaceAll("$1");
			XPathExpression expr;
			InputStream is = new ByteArrayInputStream(enclosedXMLString.getBytes());
			XPathFactory xpathFactory  = XPathFactory.newInstance();
			XPath xpath  = xpathFactory.newXPath();
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			xmldoc = builder.parse(is);

			for(int x=0; x<stringXMLTags.size(); x++){
				NodeList nodes;
				NodeList subNodes;
				String xPathString = stringXMLTags.get(x);
				if(xPathString.contains("*")){
					int counter = 1;
					boolean hasMatches = true;
					while(hasMatches){
						pattern = Pattern.compile("/\\*/");
						matcher = pattern.matcher(xPathString);
						String xPathStringCounter = matcher.replaceAll("[" + counter + "]/") + "/text()";
						expr = xpath.compile(xPathStringCounter);
						subNodes = (NodeList) expr.evaluate(xmldoc, XPathConstants.NODESET);
						if(subNodes.getLength() > 0){
							maskNode(subNodes, maskingChar);
							counter++;
						} else {
							hasMatches = false;
						}
					}
				} else {
					expr = xpath.compile(xPathString + "/text()");
					nodes = (NodeList) expr.evaluate(xmldoc, XPathConstants.NODESET);
					if(nodes.getLength() > 0){
						maskNode(nodes, maskingChar);
					}
				}
			}
			OutputFormat format = new OutputFormat (xmldoc);
			StringWriter stringOut = new StringWriter ();    
			XMLSerializer serial = new XMLSerializer (stringOut, format);
			serial.serialize(xmldoc);
			return stringOut.toString();
		} catch (Exception e){
			return e.getMessage();
		}
	}
}

