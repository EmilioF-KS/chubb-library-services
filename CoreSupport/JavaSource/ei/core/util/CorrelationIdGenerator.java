package ei.core.util;

import java.math.BigInteger;
import java.util.Random;
import java.util.UUID;

public class CorrelationIdGenerator {

	/**
	 * Generates Correlation Ids for JMS and MQ Implementations.
	 */
	public static byte[] getJMSCorrelationId() {
		// Returns a 24 byte random id
		// Can be used if a JMS correlation id is required for an outgoing request message.
		byte[] bytes = new byte[24];
		Random r = new Random();
		r.nextBytes(bytes);
		return bytes;
	}

	public static String getMQCorrelationId() {

		// This can be used if an MQ correlation id needs to be added to an
		// outgoing request message.		
		CorrelationIdGenerator generator = new CorrelationIdGenerator();		
		synchronized (generator) {			
			String corrId = generator.newCorrelationId();
			generator = null;
			//System.out.println("New Correlation Id = " + corrId);			
			return corrId;			
		}		
	}
	
	private String newCorrelationId() {
		
		char hexDigit[] = {

				'0', '1', '2', '3', '4', '5', '6', '7',

				'8', '9', 'a', 'b', 'c', 'd', 'e', 'f'

				};
		
				UUID idOne = UUID.randomUUID();												
				//System.out.println("UUID One: " + idOne.toString());				
				String charOne = idOne.toString();				
				StringBuffer buf = new StringBuffer();
				buf.append(charOne);				;
				String corridBeforeHexConv = buf.toString();
				StringBuffer hexString = new StringBuffer();
				int corrIDLen = corridBeforeHexConv.length();
				if (corrIDLen > 24)
					corrIDLen = 24;
				for (int i = 0; i < corrIDLen; i++) {
					char c = corridBeforeHexConv.charAt(i);
					byte lowByte = (byte) (c & 0xff);
					char[] array = { hexDigit[(lowByte >> 4) & 0x0f],
							hexDigit[lowByte & 0x0f] };
					hexString.append(array);
				}
				if (corrIDLen < 24)
					for (int i = 0; i < ((24 - corrIDLen) * 2); i++)
						hexString.append('0');
				return hexString.toString();		
		
	} 
	/**
	 * Returns the Hexidecimal String representation of a byte array
	 * @param bytes
	 * @return
	 */
	public static String toHexString(byte[] bytes) {
		BigInteger bi = new BigInteger(1, bytes);     
		return String.format("%0" + (bytes.length << 1) + "X", bi); 
	}
	
}
