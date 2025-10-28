
package ei.location.elgps007reply.cobol.mq;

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
 * Generated Class: ELGPS007ReplyDataBinding
 */

public class ELGPS007ReplyDataBinding  implements javax.resource.cci.Streamable, com.ibm.etools.marshall.RecordBytes, commonj.connector.runtime.RecordDataBinding, MQBodyDataBinding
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
		bufferSize_ = 492;
		initializedBuffer_ = new byte[bufferSize_];
		String tRANCODEInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tRANCODEInitialValue, initializedBuffer_, 0, "ISO-8859-1", 9, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String eRRORFLAGInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (eRRORFLAGInitialValue, initializedBuffer_, 9, "ISO-8859-1", 1, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String mSGInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (mSGInitialValue, initializedBuffer_, 10, "ISO-8859-1", 80, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALCOUNTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALCOUNTInitialValue, initializedBuffer_, 90, "ISO-8859-1", 9, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALAREXPOSUREInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALAREXPOSUREInitialValue, initializedBuffer_, 99, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARLIMITSInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARLIMITSInitialValue, initializedBuffer_, 114, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARBLKTLMTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBLKTLMTInitialValue, initializedBuffer_, 129, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARPREMIUMInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARPREMIUMInitialValue, initializedBuffer_, 144, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARBLDGEXPAInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBLDGEXPAInitialValue, initializedBuffer_, 159, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARBLDGLMTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBLDGLMTInitialValue, initializedBuffer_, 174, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARBLDGBLKTLMTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBLDGBLKTLMTInitialValue, initializedBuffer_, 189, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARBINCEXPAInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBINCEXPAInitialValue, initializedBuffer_, 204, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARBINCLMTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBINCLMTInitialValue, initializedBuffer_, 219, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARBINCBLKTLMTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBINCBLKTLMTInitialValue, initializedBuffer_, 234, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARCNTSEXPAInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARCNTSEXPAInitialValue, initializedBuffer_, 249, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARCNTSLMTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARCNTSLMTInitialValue, initializedBuffer_, 264, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARCNTSBLKTLMTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARCNTSBLKTLMTInitialValue, initializedBuffer_, 279, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARVACEXPAInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARVACEXPAInitialValue, initializedBuffer_, 294, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARVACLMTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARVACLMTInitialValue, initializedBuffer_, 309, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARVACBLKTLMTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARVACBLKTLMTInitialValue, initializedBuffer_, 324, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARBLDGPInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBLDGPInitialValue, initializedBuffer_, 339, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARBINCPInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBINCPInitialValue, initializedBuffer_, 354, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARCNTSPInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARCNTSPInitialValue, initializedBuffer_, 369, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALARVACPInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARVACPInitialValue, initializedBuffer_, 384, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALLIABLMTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALLIABLMTInitialValue, initializedBuffer_, 399, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALNOOFEMPLInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALNOOFEMPLInitialValue, initializedBuffer_, 414, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALPOLLMTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALPOLLMTInitialValue, initializedBuffer_, 429, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALCARLInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALCARLInitialValue, initializedBuffer_, 444, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALBLKTLMTInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALBLKTLMTInitialValue, initializedBuffer_, 459, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALCOUNTCOMLInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALCOUNTCOMLInitialValue, initializedBuffer_, 474, "ISO-8859-1", 9, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		String tOTALCOUNTWCOMPABLInitialValue = " ";
		MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALCOUNTWCOMPABLInitialValue, initializedBuffer_, 483, "ISO-8859-1", 9, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
	}

	/**
	 * constructor
	 * @generated
	 */
	public ELGPS007ReplyDataBinding()
	{
		initialize();
	}

	/**
	 * constructor
	 * @generated
	 */
	public ELGPS007ReplyDataBinding(java.util.HashMap valFieldNameMap)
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
		return (492);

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
	public String getTRANCODE()
	{
		String tRANCODE = null;
		tRANCODE = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 0, "ISO-8859-1", 9);
		return (tRANCODE);
	}

	/**
	 * @generated
	 */
	public void setTRANCODE (String tRANCODE)
	{
		if (tRANCODE != null) {
			if (tRANCODE.length() > 9)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tRANCODE, "9", "tRANCODE"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tRANCODE, buffer_, 0, "ISO-8859-1", 9, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getERRORFLAG()
	{
		String eRRORFLAG = null;
		eRRORFLAG = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 9, "ISO-8859-1", 1);
		return (eRRORFLAG);
	}

	/**
	 * @generated
	 */
	public void setERRORFLAG (String eRRORFLAG)
	{
		if (eRRORFLAG != null) {
			if (eRRORFLAG.length() > 1)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, eRRORFLAG, "1", "eRRORFLAG"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (eRRORFLAG, buffer_, 9, "ISO-8859-1", 1, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getMSG()
	{
		String mSG = null;
		mSG = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 10, "ISO-8859-1", 80);
		return (mSG);
	}

	/**
	 * @generated
	 */
	public void setMSG (String mSG)
	{
		if (mSG != null) {
			if (mSG.length() > 80)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, mSG, "80", "mSG"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (mSG, buffer_, 10, "ISO-8859-1", 80, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALCOUNT()
	{
		String tOTALCOUNT = null;
		tOTALCOUNT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 90, "ISO-8859-1", 9);
		return (tOTALCOUNT);
	}

	/**
	 * @generated
	 */
	public void setTOTALCOUNT (String tOTALCOUNT)
	{
		if (tOTALCOUNT != null) {
			if (tOTALCOUNT.length() > 9)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALCOUNT, "9", "tOTALCOUNT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALCOUNT, buffer_, 90, "ISO-8859-1", 9, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALAREXPOSURE()
	{
		String tOTALAREXPOSURE = null;
		tOTALAREXPOSURE = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 99, "ISO-8859-1", 15);
		return (tOTALAREXPOSURE);
	}

	/**
	 * @generated
	 */
	public void setTOTALAREXPOSURE (String tOTALAREXPOSURE)
	{
		if (tOTALAREXPOSURE != null) {
			if (tOTALAREXPOSURE.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALAREXPOSURE, "15", "tOTALAREXPOSURE"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALAREXPOSURE, buffer_, 99, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARLIMITS()
	{
		String tOTALARLIMITS = null;
		tOTALARLIMITS = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 114, "ISO-8859-1", 15);
		return (tOTALARLIMITS);
	}

	/**
	 * @generated
	 */
	public void setTOTALARLIMITS (String tOTALARLIMITS)
	{
		if (tOTALARLIMITS != null) {
			if (tOTALARLIMITS.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARLIMITS, "15", "tOTALARLIMITS"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARLIMITS, buffer_, 114, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARBLKTLMT()
	{
		String tOTALARBLKTLMT = null;
		tOTALARBLKTLMT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 129, "ISO-8859-1", 15);
		return (tOTALARBLKTLMT);
	}

	/**
	 * @generated
	 */
	public void setTOTALARBLKTLMT (String tOTALARBLKTLMT)
	{
		if (tOTALARBLKTLMT != null) {
			if (tOTALARBLKTLMT.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARBLKTLMT, "15", "tOTALARBLKTLMT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBLKTLMT, buffer_, 129, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARPREMIUM()
	{
		String tOTALARPREMIUM = null;
		tOTALARPREMIUM = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 144, "ISO-8859-1", 15);
		return (tOTALARPREMIUM);
	}

	/**
	 * @generated
	 */
	public void setTOTALARPREMIUM (String tOTALARPREMIUM)
	{
		if (tOTALARPREMIUM != null) {
			if (tOTALARPREMIUM.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARPREMIUM, "15", "tOTALARPREMIUM"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARPREMIUM, buffer_, 144, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARBLDGEXPA()
	{
		String tOTALARBLDGEXPA = null;
		tOTALARBLDGEXPA = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 159, "ISO-8859-1", 15);
		return (tOTALARBLDGEXPA);
	}

	/**
	 * @generated
	 */
	public void setTOTALARBLDGEXPA (String tOTALARBLDGEXPA)
	{
		if (tOTALARBLDGEXPA != null) {
			if (tOTALARBLDGEXPA.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARBLDGEXPA, "15", "tOTALARBLDGEXPA"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBLDGEXPA, buffer_, 159, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARBLDGLMT()
	{
		String tOTALARBLDGLMT = null;
		tOTALARBLDGLMT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 174, "ISO-8859-1", 15);
		return (tOTALARBLDGLMT);
	}

	/**
	 * @generated
	 */
	public void setTOTALARBLDGLMT (String tOTALARBLDGLMT)
	{
		if (tOTALARBLDGLMT != null) {
			if (tOTALARBLDGLMT.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARBLDGLMT, "15", "tOTALARBLDGLMT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBLDGLMT, buffer_, 174, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARBLDGBLKTLMT()
	{
		String tOTALARBLDGBLKTLMT = null;
		tOTALARBLDGBLKTLMT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 189, "ISO-8859-1", 15);
		return (tOTALARBLDGBLKTLMT);
	}

	/**
	 * @generated
	 */
	public void setTOTALARBLDGBLKTLMT (String tOTALARBLDGBLKTLMT)
	{
		if (tOTALARBLDGBLKTLMT != null) {
			if (tOTALARBLDGBLKTLMT.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARBLDGBLKTLMT, "15", "tOTALARBLDGBLKTLMT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBLDGBLKTLMT, buffer_, 189, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARBINCEXPA()
	{
		String tOTALARBINCEXPA = null;
		tOTALARBINCEXPA = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 204, "ISO-8859-1", 15);
		return (tOTALARBINCEXPA);
	}

	/**
	 * @generated
	 */
	public void setTOTALARBINCEXPA (String tOTALARBINCEXPA)
	{
		if (tOTALARBINCEXPA != null) {
			if (tOTALARBINCEXPA.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARBINCEXPA, "15", "tOTALARBINCEXPA"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBINCEXPA, buffer_, 204, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARBINCLMT()
	{
		String tOTALARBINCLMT = null;
		tOTALARBINCLMT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 219, "ISO-8859-1", 15);
		return (tOTALARBINCLMT);
	}

	/**
	 * @generated
	 */
	public void setTOTALARBINCLMT (String tOTALARBINCLMT)
	{
		if (tOTALARBINCLMT != null) {
			if (tOTALARBINCLMT.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARBINCLMT, "15", "tOTALARBINCLMT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBINCLMT, buffer_, 219, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARBINCBLKTLMT()
	{
		String tOTALARBINCBLKTLMT = null;
		tOTALARBINCBLKTLMT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 234, "ISO-8859-1", 15);
		return (tOTALARBINCBLKTLMT);
	}

	/**
	 * @generated
	 */
	public void setTOTALARBINCBLKTLMT (String tOTALARBINCBLKTLMT)
	{
		if (tOTALARBINCBLKTLMT != null) {
			if (tOTALARBINCBLKTLMT.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARBINCBLKTLMT, "15", "tOTALARBINCBLKTLMT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBINCBLKTLMT, buffer_, 234, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARCNTSEXPA()
	{
		String tOTALARCNTSEXPA = null;
		tOTALARCNTSEXPA = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 249, "ISO-8859-1", 15);
		return (tOTALARCNTSEXPA);
	}

	/**
	 * @generated
	 */
	public void setTOTALARCNTSEXPA (String tOTALARCNTSEXPA)
	{
		if (tOTALARCNTSEXPA != null) {
			if (tOTALARCNTSEXPA.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARCNTSEXPA, "15", "tOTALARCNTSEXPA"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARCNTSEXPA, buffer_, 249, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARCNTSLMT()
	{
		String tOTALARCNTSLMT = null;
		tOTALARCNTSLMT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 264, "ISO-8859-1", 15);
		return (tOTALARCNTSLMT);
	}

	/**
	 * @generated
	 */
	public void setTOTALARCNTSLMT (String tOTALARCNTSLMT)
	{
		if (tOTALARCNTSLMT != null) {
			if (tOTALARCNTSLMT.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARCNTSLMT, "15", "tOTALARCNTSLMT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARCNTSLMT, buffer_, 264, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARCNTSBLKTLMT()
	{
		String tOTALARCNTSBLKTLMT = null;
		tOTALARCNTSBLKTLMT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 279, "ISO-8859-1", 15);
		return (tOTALARCNTSBLKTLMT);
	}

	/**
	 * @generated
	 */
	public void setTOTALARCNTSBLKTLMT (String tOTALARCNTSBLKTLMT)
	{
		if (tOTALARCNTSBLKTLMT != null) {
			if (tOTALARCNTSBLKTLMT.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARCNTSBLKTLMT, "15", "tOTALARCNTSBLKTLMT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARCNTSBLKTLMT, buffer_, 279, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARVACEXPA()
	{
		String tOTALARVACEXPA = null;
		tOTALARVACEXPA = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 294, "ISO-8859-1", 15);
		return (tOTALARVACEXPA);
	}

	/**
	 * @generated
	 */
	public void setTOTALARVACEXPA (String tOTALARVACEXPA)
	{
		if (tOTALARVACEXPA != null) {
			if (tOTALARVACEXPA.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARVACEXPA, "15", "tOTALARVACEXPA"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARVACEXPA, buffer_, 294, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARVACLMT()
	{
		String tOTALARVACLMT = null;
		tOTALARVACLMT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 309, "ISO-8859-1", 15);
		return (tOTALARVACLMT);
	}

	/**
	 * @generated
	 */
	public void setTOTALARVACLMT (String tOTALARVACLMT)
	{
		if (tOTALARVACLMT != null) {
			if (tOTALARVACLMT.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARVACLMT, "15", "tOTALARVACLMT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARVACLMT, buffer_, 309, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARVACBLKTLMT()
	{
		String tOTALARVACBLKTLMT = null;
		tOTALARVACBLKTLMT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 324, "ISO-8859-1", 15);
		return (tOTALARVACBLKTLMT);
	}

	/**
	 * @generated
	 */
	public void setTOTALARVACBLKTLMT (String tOTALARVACBLKTLMT)
	{
		if (tOTALARVACBLKTLMT != null) {
			if (tOTALARVACBLKTLMT.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARVACBLKTLMT, "15", "tOTALARVACBLKTLMT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARVACBLKTLMT, buffer_, 324, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARBLDGP()
	{
		String tOTALARBLDGP = null;
		tOTALARBLDGP = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 339, "ISO-8859-1", 15);
		return (tOTALARBLDGP);
	}

	/**
	 * @generated
	 */
	public void setTOTALARBLDGP (String tOTALARBLDGP)
	{
		if (tOTALARBLDGP != null) {
			if (tOTALARBLDGP.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARBLDGP, "15", "tOTALARBLDGP"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBLDGP, buffer_, 339, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARBINCP()
	{
		String tOTALARBINCP = null;
		tOTALARBINCP = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 354, "ISO-8859-1", 15);
		return (tOTALARBINCP);
	}

	/**
	 * @generated
	 */
	public void setTOTALARBINCP (String tOTALARBINCP)
	{
		if (tOTALARBINCP != null) {
			if (tOTALARBINCP.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARBINCP, "15", "tOTALARBINCP"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARBINCP, buffer_, 354, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARCNTSP()
	{
		String tOTALARCNTSP = null;
		tOTALARCNTSP = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 369, "ISO-8859-1", 15);
		return (tOTALARCNTSP);
	}

	/**
	 * @generated
	 */
	public void setTOTALARCNTSP (String tOTALARCNTSP)
	{
		if (tOTALARCNTSP != null) {
			if (tOTALARCNTSP.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARCNTSP, "15", "tOTALARCNTSP"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARCNTSP, buffer_, 369, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALARVACP()
	{
		String tOTALARVACP = null;
		tOTALARVACP = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 384, "ISO-8859-1", 15);
		return (tOTALARVACP);
	}

	/**
	 * @generated
	 */
	public void setTOTALARVACP (String tOTALARVACP)
	{
		if (tOTALARVACP != null) {
			if (tOTALARVACP.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALARVACP, "15", "tOTALARVACP"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALARVACP, buffer_, 384, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALLIABLMT()
	{
		String tOTALLIABLMT = null;
		tOTALLIABLMT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 399, "ISO-8859-1", 15);
		return (tOTALLIABLMT);
	}

	/**
	 * @generated
	 */
	public void setTOTALLIABLMT (String tOTALLIABLMT)
	{
		if (tOTALLIABLMT != null) {
			if (tOTALLIABLMT.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALLIABLMT, "15", "tOTALLIABLMT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALLIABLMT, buffer_, 399, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALNOOFEMPL()
	{
		String tOTALNOOFEMPL = null;
		tOTALNOOFEMPL = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 414, "ISO-8859-1", 15);
		return (tOTALNOOFEMPL);
	}

	/**
	 * @generated
	 */
	public void setTOTALNOOFEMPL (String tOTALNOOFEMPL)
	{
		if (tOTALNOOFEMPL != null) {
			if (tOTALNOOFEMPL.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALNOOFEMPL, "15", "tOTALNOOFEMPL"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALNOOFEMPL, buffer_, 414, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALPOLLMT()
	{
		String tOTALPOLLMT = null;
		tOTALPOLLMT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 429, "ISO-8859-1", 15);
		return (tOTALPOLLMT);
	}

	/**
	 * @generated
	 */
	public void setTOTALPOLLMT (String tOTALPOLLMT)
	{
		if (tOTALPOLLMT != null) {
			if (tOTALPOLLMT.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALPOLLMT, "15", "tOTALPOLLMT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALPOLLMT, buffer_, 429, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALCARL()
	{
		String tOTALCARL = null;
		tOTALCARL = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 444, "ISO-8859-1", 15);
		return (tOTALCARL);
	}

	/**
	 * @generated
	 */
	public void setTOTALCARL (String tOTALCARL)
	{
		if (tOTALCARL != null) {
			if (tOTALCARL.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALCARL, "15", "tOTALCARL"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALCARL, buffer_, 444, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALBLKTLMT()
	{
		String tOTALBLKTLMT = null;
		tOTALBLKTLMT = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 459, "ISO-8859-1", 15);
		return (tOTALBLKTLMT);
	}

	/**
	 * @generated
	 */
	public void setTOTALBLKTLMT (String tOTALBLKTLMT)
	{
		if (tOTALBLKTLMT != null) {
			if (tOTALBLKTLMT.length() > 15)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALBLKTLMT, "15", "tOTALBLKTLMT"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALBLKTLMT, buffer_, 459, "ISO-8859-1", 15, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALCOUNTCOML()
	{
		String tOTALCOUNTCOML = null;
		tOTALCOUNTCOML = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 474, "ISO-8859-1", 9);
		return (tOTALCOUNTCOML);
	}

	/**
	 * @generated
	 */
	public void setTOTALCOUNTCOML (String tOTALCOUNTCOML)
	{
		if (tOTALCOUNTCOML != null) {
			if (tOTALCOUNTCOML.length() > 9)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALCOUNTCOML, "9", "tOTALCOUNTCOML"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALCOUNTCOML, buffer_, 474, "ISO-8859-1", 9, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
		}
	}

	
	/**
	 * @generated
	 */
	public String getTOTALCOUNTWCOMPABL()
	{
		String tOTALCOUNTWCOMPABL = null;
		tOTALCOUNTWCOMPABL = MarshallStringUtils.unmarshallFixedLengthStringFromBuffer (buffer_, 483, "ISO-8859-1", 9);
		return (tOTALCOUNTWCOMPABL);
	}

	/**
	 * @generated
	 */
	public void setTOTALCOUNTWCOMPABL (String tOTALCOUNTWCOMPABL)
	{
		if (tOTALCOUNTWCOMPABL != null) {
			if (tOTALCOUNTWCOMPABL.length() > 9)
				throw new IllegalArgumentException(MarshallResource.instance().getString(MarshallResource.IWAA0124E, tOTALCOUNTWCOMPABL, "9", "tOTALCOUNTWCOMPABL"));
			MarshallStringUtils.marshallFixedLengthStringIntoBuffer (tOTALCOUNTWCOMPABL, buffer_, 483, "ISO-8859-1", 9, MarshallStringUtils.STRING_JUSTIFICATION_LEFT, " ");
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
		DataObject dataObject = BOfactory_.create("http://ei/location/elgps007_reply", "ELGPS007Reply");

		try { dataObject.setString (0, getTRANCODE()); } catch (Exception exc) {}
		try { dataObject.setString (1, getERRORFLAG()); } catch (Exception exc) {}
		try { dataObject.setString (2, getMSG()); } catch (Exception exc) {}
		try { dataObject.setString (3, getTOTALCOUNT()); } catch (Exception exc) {}
		try { dataObject.setString (4, getTOTALAREXPOSURE()); } catch (Exception exc) {}
		try { dataObject.setString (5, getTOTALARLIMITS()); } catch (Exception exc) {}
		try { dataObject.setString (6, getTOTALARBLKTLMT()); } catch (Exception exc) {}
		try { dataObject.setString (7, getTOTALARPREMIUM()); } catch (Exception exc) {}
		try { dataObject.setString (8, getTOTALARBLDGEXPA()); } catch (Exception exc) {}
		try { dataObject.setString (9, getTOTALARBLDGLMT()); } catch (Exception exc) {}
		try { dataObject.setString (10, getTOTALARBLDGBLKTLMT()); } catch (Exception exc) {}
		try { dataObject.setString (11, getTOTALARBINCEXPA()); } catch (Exception exc) {}
		try { dataObject.setString (12, getTOTALARBINCLMT()); } catch (Exception exc) {}
		try { dataObject.setString (13, getTOTALARBINCBLKTLMT()); } catch (Exception exc) {}
		try { dataObject.setString (14, getTOTALARCNTSEXPA()); } catch (Exception exc) {}
		try { dataObject.setString (15, getTOTALARCNTSLMT()); } catch (Exception exc) {}
		try { dataObject.setString (16, getTOTALARCNTSBLKTLMT()); } catch (Exception exc) {}
		try { dataObject.setString (17, getTOTALARVACEXPA()); } catch (Exception exc) {}
		try { dataObject.setString (18, getTOTALARVACLMT()); } catch (Exception exc) {}
		try { dataObject.setString (19, getTOTALARVACBLKTLMT()); } catch (Exception exc) {}
		try { dataObject.setString (20, getTOTALARBLDGP()); } catch (Exception exc) {}
		try { dataObject.setString (21, getTOTALARBINCP()); } catch (Exception exc) {}
		try { dataObject.setString (22, getTOTALARCNTSP()); } catch (Exception exc) {}
		try { dataObject.setString (23, getTOTALARVACP()); } catch (Exception exc) {}
		try { dataObject.setString (24, getTOTALLIABLMT()); } catch (Exception exc) {}
		try { dataObject.setString (25, getTOTALNOOFEMPL()); } catch (Exception exc) {}
		try { dataObject.setString (26, getTOTALPOLLMT()); } catch (Exception exc) {}
		try { dataObject.setString (27, getTOTALCARL()); } catch (Exception exc) {}
		try { dataObject.setString (28, getTOTALBLKTLMT()); } catch (Exception exc) {}
		try { dataObject.setString (29, getTOTALCOUNTCOML()); } catch (Exception exc) {}
		try { dataObject.setString (30, getTOTALCOUNTWCOMPABL()); } catch (Exception exc) {}

		return (dataObject);
	}

	/**
	 * @generated
	 */
	public void setDataObject (DataObject dataObject) throws DataBindingException
	{
		if (dataObject.isSet (0))
			setTRANCODE (dataObject.getString (0));
		if (dataObject.isSet (1))
			setERRORFLAG (dataObject.getString (1));
		if (dataObject.isSet (2))
			setMSG (dataObject.getString (2));
		if (dataObject.isSet (3))
			setTOTALCOUNT (dataObject.getString (3));
		if (dataObject.isSet (4))
			setTOTALAREXPOSURE (dataObject.getString (4));
		if (dataObject.isSet (5))
			setTOTALARLIMITS (dataObject.getString (5));
		if (dataObject.isSet (6))
			setTOTALARBLKTLMT (dataObject.getString (6));
		if (dataObject.isSet (7))
			setTOTALARPREMIUM (dataObject.getString (7));
		if (dataObject.isSet (8))
			setTOTALARBLDGEXPA (dataObject.getString (8));
		if (dataObject.isSet (9))
			setTOTALARBLDGLMT (dataObject.getString (9));
		if (dataObject.isSet (10))
			setTOTALARBLDGBLKTLMT (dataObject.getString (10));
		if (dataObject.isSet (11))
			setTOTALARBINCEXPA (dataObject.getString (11));
		if (dataObject.isSet (12))
			setTOTALARBINCLMT (dataObject.getString (12));
		if (dataObject.isSet (13))
			setTOTALARBINCBLKTLMT (dataObject.getString (13));
		if (dataObject.isSet (14))
			setTOTALARCNTSEXPA (dataObject.getString (14));
		if (dataObject.isSet (15))
			setTOTALARCNTSLMT (dataObject.getString (15));
		if (dataObject.isSet (16))
			setTOTALARCNTSBLKTLMT (dataObject.getString (16));
		if (dataObject.isSet (17))
			setTOTALARVACEXPA (dataObject.getString (17));
		if (dataObject.isSet (18))
			setTOTALARVACLMT (dataObject.getString (18));
		if (dataObject.isSet (19))
			setTOTALARVACBLKTLMT (dataObject.getString (19));
		if (dataObject.isSet (20))
			setTOTALARBLDGP (dataObject.getString (20));
		if (dataObject.isSet (21))
			setTOTALARBINCP (dataObject.getString (21));
		if (dataObject.isSet (22))
			setTOTALARCNTSP (dataObject.getString (22));
		if (dataObject.isSet (23))
			setTOTALARVACP (dataObject.getString (23));
		if (dataObject.isSet (24))
			setTOTALLIABLMT (dataObject.getString (24));
		if (dataObject.isSet (25))
			setTOTALNOOFEMPL (dataObject.getString (25));
		if (dataObject.isSet (26))
			setTOTALPOLLMT (dataObject.getString (26));
		if (dataObject.isSet (27))
			setTOTALCARL (dataObject.getString (27));
		if (dataObject.isSet (28))
			setTOTALBLKTLMT (dataObject.getString (28));
		if (dataObject.isSet (29))
			setTOTALCOUNTCOML (dataObject.getString (29));
		if (dataObject.isSet (30))
			setTOTALCOUNTWCOMPABL (dataObject.getString (30));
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