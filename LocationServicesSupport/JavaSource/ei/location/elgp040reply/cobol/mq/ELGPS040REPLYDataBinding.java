
package ei.location.elgp040reply.cobol.mq;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import com.ibm.etools.marshall.util.*;
import commonj.connector.runtime.DataBindingException;
import commonj.sdo.DataObject;
import java.io.IOException;
import java.util.List;
import java.util.Iterator;
import com.ibm.mq.data.MQDataInputStream;
import com.ibm.mq.data.MQDataOutputStream;
import com.ibm.websphere.sca.mq.data.MQBodyDataBinding;
import com.ibm.websphere.sca.mq.structures.MQMD;
import com.ibm.websphere.sca.mq.structures.MQCIH;
import com.ibm.websphere.sca.mq.structures.MQHeader;


/**
 * @generated
 * Generated Class: ELGPS040REPLYDataBinding
 */

public class ELGPS040REPLYDataBinding  implements javax.resource.cci.Streamable, com.ibm.etools.marshall.RecordBytes, commonj.connector.runtime.RecordDataBinding, MQBodyDataBinding
{
	private static final long serialVersionUID = 1L;
	/**
	 * @generated
	 */
	private byte[] buffer_ = null;
	/**
	 * @generated
	 */
	private static final int bufferSize_;
	/**
	 * @generated
	 */
	private static final byte[] initializedBuffer_;
	/**
	 * @generated
	 */
	protected static java.util.HashMap getterMap_ = null;
	/**
	 * @generated
	 */
	private java.util.HashMap valFieldNameMap_ = null;
	/**
	 * @generated
	 */
	private static com.ibm.websphere.bo.BOFactory BOfactory_ = null;

	public final static String MQSTR = "MQSTR";
	public final static String CICSSTR = "MQCICS";
	private String format_ = CICSSTR;
	private boolean isBusinessException_ = false;


	/**
	 * initializer
	 * @generated
	 */
	static
	{
		bufferSize_ = 228;
		initializedBuffer_ = new byte[bufferSize_];
		String tRANCODE040InitialValue = "         ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tRANCODE040InitialValue, initializedBuffer_, 0, "8859-1", 9, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, null);
		String eRRORFLAG040InitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (eRRORFLAG040InitialValue, initializedBuffer_, 9, "8859-1", 1, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, null);
		String mSG040InitialValue = "                                                                                ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (mSG040InitialValue, initializedBuffer_, 10, "8859-1", 80, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, null);
		String mATCHTYPEInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (mATCHTYPEInitialValue, initializedBuffer_, 90, "8859-1", 1, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, null);
		String mATCHTYPEDATAInitialValue = "                                                                                                                                         ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (mATCHTYPEDATAInitialValue, initializedBuffer_, 91, "8859-1", 137, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, null);
	}

	/**
	 * constructor
	 * @generated
	 */
	public ELGPS040REPLYDataBinding()
	{
		initialize();
	}

	/**
	 * constructor
	 * @generated
	 */
	public ELGPS040REPLYDataBinding(java.util.HashMap valFieldNameMap)
	{
		valFieldNameMap_ = valFieldNameMap;
		initialize();
	}

	/**
	 * @generated
	 * initialize
	 */
	public void initialize()
	{
		buffer_ = new byte[bufferSize_];

		System.arraycopy (initializedBuffer_, 0, buffer_, 0, bufferSize_);
	}

	/**
	 * @generated
	 * @see javax.resource.cci.Streamable#read(java.io.InputStream)
	 */
	public void read (java.io.InputStream inputStream) throws java.io.IOException
	{
		byte[] input = new byte[inputStream.available()];
		inputStream.read (input);
		buffer_ = input;
		if (buffer_.length < getSize())
		{
			byte[] b = new byte[getSize()];
			System.arraycopy (initializedBuffer_, 0, b, 0, b.length);
			System.arraycopy (input, 0, b, 0, input.length);
			buffer_ = b;
		}
	}

	/**
	 * @generated
	 * @see javax.resource.cci.Streamable#write(java.io.OutputStream)
	 */
	public void write (java.io.OutputStream outputStream) throws java.io.IOException
	{
		outputStream.write (buffer_, 0, getSize());
	}

	/**
	 * @generated
	 * @see javax.resource.cci.Record#getRecordName()
	 */
	public String getRecordName()
	{
			return (this.getClass().getName());
	}

	/**
	 * @generated
	 * @see javax.resource.cci.Record#setRecordName(String)
	 */
	public void setRecordName (String recordName)
	{
		return;
	}

	/**
	 * @generated
	 * @see javax.resource.cci.Record#setRecordShortDescription(String)
	 */
	public void setRecordShortDescription (String shortDescription)
	{
		return;
	}

	/**
	 * @generated
	 * @see javax.resource.cci.Record#getRecordShortDescription()
	 */
	public String getRecordShortDescription()
	{
		return (this.getClass().getName());
	}

	/**
	 * @generated
	 * @see javax.resource.cci.Record#clone()
	 */
	public Object clone() throws CloneNotSupportedException
	{
		return (super.clone());
	}

	/**
	 * @generated
	 * @see javax.resource.cci.Record#equals
	 */
	public boolean equals (Object object)
	{
		return (super.equals(object));
	}

	/**
	 * @generated
	 * @see javax.resource.cci.Record#hashCode
	 */
	public int hashCode()
	{
		return (super.hashCode());
	}

	/**
	 * @generated
	 * @see com.ibm.etools.marshall.RecordBytes#getBytes
	 */
	public byte[] getBytes()
	{
		return (buffer_);
	}

	/**
	 * @generated
	 * @see com.ibm.etools.marshall.RecordBytes#setBytes
	 */
	public void setBytes (byte[] bytes)
	{
		buffer_ = bytes;
	}
	
	/**
	 * @generated
	 * @see com.ibm.etools.marshall.RecordBytes#getSize
	 */
	public int getSize()
	{
		return (228);

	}

	/**
	 * @generated
	 */
	public boolean match (Object obj)
	{
		if (obj == null)
			return (false);
		if (obj.getClass().isArray())
		{
			byte[] currBytes = buffer_;
			try
			{
				byte[] objByteArray = (byte[])obj;
				if (objByteArray.length != buffer_.length)
					return (false);
				buffer_ = objByteArray;
			}
			catch (ClassCastException exc)
			{
				return (false);
			}
			finally
			{
				buffer_ = currBytes;
			}
		}
		else
			return (false);
		
		return (true);

	}

	/**
	 * @generated
	 */
	public void populate (Object obj)
	{
		if (obj.getClass().isArray())
		{
			try {
				buffer_ = (byte[]) obj;
			} catch (ClassCastException exc) { }
		}
	}

	/**
	 * @generated
	 * @see java.lang.Object#toString
	 */
	public String toString()
	{
		StringBuffer sb = new StringBuffer(super.toString());
		sb.append ("\n");
		ConversionUtils.dumpBytes (sb, buffer_);
		return (sb.toString());
	}

	/**
	 * @generated
	 * wrappedGetNumber
	 */
	public Number wrappedGetNumber (String propertyName)
	{
		Number result = null;

		if (getterMap_ == null)
		{
			synchronized (initializedBuffer_)
			{
				if (getterMap_ == null)
				{
					java.util.HashMap getterMap = new java.util.HashMap();
					try
					{
						BeanInfo info = Introspector.getBeanInfo (this.getClass());
						PropertyDescriptor[] props = info.getPropertyDescriptors();
	
						for (int i = 0; i < props.length; i++)
						{
							String propName = props[i].getName();
							getterMap.put (propName, props[i].getReadMethod());
						}
					}
					catch (IntrospectionException exc) { }
					getterMap_ = getterMap;
				}
			}
		}

		Method method = (Method)getterMap_.get(propertyName);
		if (method != null)
		{
			try
			{
				result = (Number)method.invoke(this, new Object[0]);
			}
			catch (Exception exc) { }
		}

		return (result);
	}


	/**
	 * @generated
	 * evaluateMap
	 */
	public java.util.HashMap evaluateMap (java.util.HashMap valFieldNameMap)
	{
		if (valFieldNameMap == null)
			return (null);
		java.util.HashMap returnMap = new java.util.HashMap(valFieldNameMap.size());
		java.util.Set aSet = valFieldNameMap.entrySet();

		for (java.util.Iterator cursor = aSet.iterator(); cursor.hasNext();)
		{
			java.util.Map.Entry element = (java.util.Map.Entry)cursor.next();
			String key = (String)element.getKey();
			String fieldName = (String)element.getValue();
			Number fieldValue = wrappedGetNumber(fieldName);
			if (fieldValue == null)
				fieldValue = new Integer(0);
			returnMap.put(key, fieldValue);
		}

		return (returnMap);
	}

	/**
	 * @generated
	 * Returns the integer value of the formula string for an offset or size.
	 * @return The integer value of the formula string for an offset or size.
	 * @param formula The formula to be evaluated.
	 * @param valFieldNameMap A map of val() formulas to field names.
	 * @param fh The format handler associated with the valFieldNameMap.
	 * @throws IllegalArgumentException if the formula is null.
	 *
	 * The formula can be comprised of the following functions:
	 * neg(x)   := -x       // prefix negate
	 * add(x,y) := x+y      // infix add
	 * sub(x,y) := x-y      // infix subtract
	 * mpy(x,y) := x*y      // infix multiply
	 * div(x,y) := x/y      // infix divide
	 * max(x,y) := max(x,y)
	 * min(x,y) := min(x,y)
	 *
	 * mod(x,y) := x mod y
	 *
	 * The mod function is defined as mod(x,y) = r where r is the smallest non-negative integer
	 * such that x-r is evenly divisible by y. So mod(7,4) is 3, but mod(-7,4) is 1. If y is a
	 * power of 2, then mod(x,y) is equal to the bitwise-and of x and y-1.
	 *
	 * val(1, m, n, o,..)
	 *
	 * The val function returns the value of a field in the model. The val function takes one
	 * or more arguments, and the first argument refers to a level-1 field in the type model and must be either:
	 *    - the name of a level-1 field described in the language model
	 *    - the integer 1 (indicating that the level-1 parent of the current structure is meant)
	 * If the first argument to the val function is the integer 1, then and only then are subsequent arguments
	 * permitted. These subsequent arguments are integers that the specify the ordinal number within its
	 * substructure of the subfield that should be dereferenced.
	 */

	public int evaluateFormula (String formula, java.util.HashMap valFieldNameMap) throws IllegalArgumentException
	{
	   if (formula == null)
	      throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.MARSHRT_FORMULA_NULL));

	   int result = 0;

	   int index = formula.indexOf("(");

	   if (index == -1)           // It's a number not an expression
	   {
	      try
	      {
	         result = Integer.parseInt (formula);
	      }
	      catch (Exception exc) { }

	      return (result);
	   }

	   // Determine the outermost function
	   String function = formula.substring (0, index);

	   if (function.equalsIgnoreCase ("val"))
	   {
	      Object field = valFieldNameMap.get (formula);
	      if (field == null)
	         return (0);

			if (field instanceof String)
			{
				Number num = wrappedGetNumber ((String)field);
				if (num == null)     // Element does not exist
					return (0);
				result = num.intValue();
			}
         else if (field instanceof Number)
            result = ((Number)field).intValue();
         else
         	return (0);

	      return (result);
	   }
	   else if (function.equalsIgnoreCase ("neg"))
	   {
	      // The new formula is the content between the brackets
	      formula = formula.substring (index+1, formula.length()-1);
	      result = -1 * evaluateFormula (formula, valFieldNameMap);
	      return (result);
	   }
	   else
	   {
	      // Get the contents between the outermost brackets
	      formula = formula.substring (index+1, formula.length()-1);
	      char[] formulaChars = formula.toCharArray();

	      // Get the left side and the right side of the operation

	      int brackets = 0;
	      int i = 0;

	      for ( ; i < formulaChars.length; i++)
	      {
	         if (formulaChars[i] == '(')
	            brackets++;
	         else if (formulaChars[i] == ')')
	            brackets--;
	         else if (formulaChars[i] == ',')
	         {
	            if (brackets == 0)
	               break;
	         }
	      }

	      String leftSide = "0";
	      String rightSide = "0";

	      leftSide = formula.substring (0, i);
	      rightSide = formula.substring (i+1);

	      if (function.equalsIgnoreCase ("add"))
	         result = evaluateFormula (leftSide, valFieldNameMap) + evaluateFormula (rightSide, valFieldNameMap);
	      else if (function.equalsIgnoreCase ("mpy"))
	         result = evaluateFormula (leftSide, valFieldNameMap) * evaluateFormula (rightSide, valFieldNameMap);
	      else if (function.equalsIgnoreCase ("sub"))
	         result = evaluateFormula (leftSide, valFieldNameMap) - evaluateFormula (rightSide, valFieldNameMap);
	      else if (function.equalsIgnoreCase ("div"))
	         result = evaluateFormula (leftSide, valFieldNameMap) / evaluateFormula (rightSide, valFieldNameMap);
	      else if (function.equalsIgnoreCase ("max"))
	         result = Math.max (evaluateFormula (leftSide, valFieldNameMap), evaluateFormula (rightSide, valFieldNameMap));
	      else if (function.equalsIgnoreCase ("min"))
	         result = Math.min (evaluateFormula (leftSide, valFieldNameMap),  evaluateFormula (rightSide, valFieldNameMap));
	      else if (function.equalsIgnoreCase ("mod"))
	         result = evaluateFormula (leftSide, valFieldNameMap) % evaluateFormula (rightSide, valFieldNameMap);
	   }

	   return (result);
	}

	/**
	 * @generated
	 */
	public String getTRANCODE040()
	{
		String tRANCODE040 = null;
		tRANCODE040 = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 0, "8859-1", 9);
		return (tRANCODE040);
	}

	/**
	 * @generated
	 */
	public void setTRANCODE040 (String tRANCODE040)
	{
		if (tRANCODE040 != null) {
			if (tRANCODE040.length() > 9)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tRANCODE040, "9", "tRANCODE040"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tRANCODE040, buffer_, 0, "8859-1", 9, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, null);
		}
	}

	
	/**
	 * @generated
	 */
	public String getERRORFLAG040()
	{
		String eRRORFLAG040 = null;
		eRRORFLAG040 = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 9, "8859-1", 1);
		return (eRRORFLAG040);
	}

	/**
	 * @generated
	 */
	public void setERRORFLAG040 (String eRRORFLAG040)
	{
		if (eRRORFLAG040 != null) {
			if (eRRORFLAG040.length() > 1)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, eRRORFLAG040, "1", "eRRORFLAG040"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (eRRORFLAG040, buffer_, 9, "8859-1", 1, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, null);
		}
	}

	
	/**
	 * @generated
	 */
	public String getMSG040()
	{
		String mSG040 = null;
		mSG040 = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 10, "8859-1", 80);
		return (mSG040);
	}

	/**
	 * @generated
	 */
	public void setMSG040 (String mSG040)
	{
		if (mSG040 != null) {
			if (mSG040.length() > 80)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, mSG040, "80", "mSG040"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (mSG040, buffer_, 10, "8859-1", 80, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, null);
		}
	}

	
	/**
	 * @generated
	 */
	public String getMATCHTYPE()
	{
		String mATCHTYPE = null;
		mATCHTYPE = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 90, "8859-1", 1);
		return (mATCHTYPE);
	}

	/**
	 * @generated
	 */
	public void setMATCHTYPE (String mATCHTYPE)
	{
		if (mATCHTYPE != null) {
			if (mATCHTYPE.length() > 1)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, mATCHTYPE, "1", "mATCHTYPE"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (mATCHTYPE, buffer_, 90, "8859-1", 1, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, null);
		}
	}

	
	/**
	 * @generated
	 */
	public String getMATCHTYPEDATA()
	{
		String mATCHTYPEDATA = null;
		mATCHTYPEDATA = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 91, "8859-1", 137);
		return (mATCHTYPEDATA);
	}

	/**
	 * @generated
	 */
	public void setMATCHTYPEDATA (String mATCHTYPEDATA)
	{
		if (mATCHTYPEDATA != null) {
			if (mATCHTYPEDATA.length() > 137)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, mATCHTYPEDATA, "137", "mATCHTYPEDATA"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (mATCHTYPEDATA, buffer_, 91, "8859-1", 137, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, null);
		}
	}

	

	/**
	 * @generated
	 */
	public DataObject getDataObject() throws DataBindingException
	{
		if (BOfactory_ == null)
		{
			synchronized (initializedBuffer_)
			{
				if (BOfactory_ == null)
				{
					com.ibm.websphere.sca.ServiceManager serviceManager = new com.ibm.websphere.sca.ServiceManager();
					BOfactory_ = (com.ibm.websphere.bo.BOFactory)serviceManager.locateService("com/ibm/websphere/bo/BOFactory");
				}
			}
		}
		DataObject dataObject = BOfactory_.create("http://ei/location/elgp040_reply", "ELGPS040REPLY");

		try { dataObject.setString (0, getTRANCODE040()); } catch (Exception exc) {}
		try { dataObject.setString (1, getERRORFLAG040()); } catch (Exception exc) {}
		try { dataObject.setString (2, getMSG040()); } catch (Exception exc) {}
		try { dataObject.setString (3, getMATCHTYPE()); } catch (Exception exc) {}
		try { dataObject.setString (4, getMATCHTYPEDATA()); } catch (Exception exc) {}

		return (dataObject);
	}

	/**
	 * @generated
	 */
	public void setDataObject (DataObject dataObject) throws DataBindingException
	{
		if (dataObject.isSet (0))
			setTRANCODE040 (dataObject.getString (0));
		if (dataObject.isSet (1))
			setERRORFLAG040 (dataObject.getString (1));
		if (dataObject.isSet (2))
			setMSG040 (dataObject.getString (2));
		if (dataObject.isSet (3))
			setMATCHTYPE (dataObject.getString (3));
		if (dataObject.isSet (4))
			setMATCHTYPEDATA (dataObject.getString (4));
	}

	public void read (MQMD md, List headers, MQDataInputStream input) throws IOException
	{
		if ((headers != null) && !headers.isEmpty())
		{
			MQCIH mqcih = getMqcihHeader(headers);
			if ((mqcih != null) && (mqcih.getReturnCode() != 0))
			{
				StringBuffer sb = new StringBuffer("MQCICS Exception: Return Code = ");
				sb.append (mqcih.getReturnCode());
				sb.append (", Reason Code = ");
				sb.append (mqcih.getReason());
				sb.append (", Comp Code = ");
				sb.append (mqcih.getCompCode());
				sb.append (", Abend Code = ");
				sb.append (mqcih.getAbendCode());
				sb.append (", Function = ");
				sb.append (mqcih.getFunction());
				sb.append (", Error Code = ");
				sb.append (mqcih.getReserved3());
				throw new IOException(sb.toString());
			}
		}

		read (input);
	}

	public void write (MQMD md, List headers, MQDataOutputStream output) throws IOException
	{
		if ((headers != null) && !headers.isEmpty())
		{
			MQCIH mqcih = getMqcihHeader(headers);
			if (mqcih != null)
				format_ = "";
		}
		else
		{
			format_ = MQSTR;
		}

		output.write (buffer_, 0, getSize());
	}

	private MQCIH getMqcihHeader (List headers)
	{
		for (Iterator iter = headers.iterator(); iter.hasNext();)
		{
			Object header = (Object)iter.next();
			if (header instanceof MQHeader)
			{
				if (((MQHeader)header).getFormat().equalsIgnoreCase (CICSSTR))
				{
					return (MQCIH)((MQHeader)header).getValue();
				}
			}
		}

		return (null);
	}

	public boolean isBusinessException()
	{
		return (isBusinessException_);
	}

	public void setBusinessException (boolean isBusinessException)
	{
		isBusinessException_ = isBusinessException;
	}

	public String getFormat()
	{
		return (format_);
	}

	public void setFormat (String format)
	{
		format_ = format;
	}

}