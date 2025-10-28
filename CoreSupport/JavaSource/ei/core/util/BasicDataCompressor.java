package ei.core.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.logging.Level;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

import com.ibm.websphere.sca.ServiceBusinessException;

import ei.core.logger.BasicDataCompressorLogger;

public class BasicDataCompressor {

	private static BasicDataCompressorLogger logger = BasicDataCompressorLogger.getLogger();
	
	/**
	 * Default Constructor
	 * 
	 */
	public BasicDataCompressor() {
		super();
	}
	
	/**
	 * Compress the data in parameter dataString using gzip.  Return the compressed data as a byte array.
	 * If encodingTypeCode is provided, use it when creating the byte array that will be used as input to gzip; otherwise 
	 * use the default encoding type.
	 * 
	 * @param dataString String
	 * @param encodingTypeCode String
	 * @return byte[] compressedBytes
	 */
	public byte[] compressData(String dataString, String encodingTypeCode) throws ServiceBusinessException {
		
		logger.log(Level.INFO, this.getClass().getName() + ": Entering CompressData method", this.getClass().getName(), "CompressData");
		logger.log(Level.FINE, this.getClass().getName() + ": Parameter dataString: " + dataString, this.getClass().getName(), "CompressData");
		logger.log(Level.FINE, this.getClass().getName() + ": Parameter encodingTypeCode: " + encodingTypeCode, this.getClass().getName(), "CompressData");
		
		byte[] decompressedBytes = null;
		byte[] compressedBytes = null;
		
		try {
			if (encodingTypeCode == null){
				decompressedBytes = dataString.getBytes(); //use the default encoding
			} else {
				decompressedBytes = dataString.getBytes(encodingTypeCode);
			}
			logger.log(Level.FINE, this.getClass().getName() + ": Length of input string as bytes: " + new Integer(decompressedBytes.length).toString(), this.getClass().getName(), "CompressData");
			ByteArrayOutputStream baos = new ByteArrayOutputStream(decompressedBytes.length);
			GZIPOutputStream gzipOutputStream = new GZIPOutputStream(baos, decompressedBytes.length);
			gzipOutputStream.write(decompressedBytes, 0, decompressedBytes.length);
			gzipOutputStream.close();
			compressedBytes = baos.toByteArray();
			baos.close();
		} catch (UnsupportedEncodingException uee){
			//Specifically catching this exception because it does not come with a message - only way to indicate what the problem actually is
			logger.log(Level.INFO, this.getClass().getName()+ ": Exiting CompressData method with UnsupportedEncodingException: " + uee.getMessage(), this.getClass().getName(), "CompressData");
			throw new ServiceBusinessException(uee);
		} catch (IOException ioe){
			logger.log(Level.INFO, this.getClass().getName()+ ": Exiting CompressData method with errors: " + ioe.getMessage(), this.getClass().getName(), "CompressData");
			throw new ServiceBusinessException(ioe);
		} catch (Exception e){
			logger.log(Level.INFO, this.getClass().getName()+ ": Exiting CompressData method with errors: " + e.getMessage(), this.getClass().getName(), "CompressData");
			throw new ServiceBusinessException(e);
		}
		
		logger.log(Level.FINE, this.getClass().getName() + ": Compressed byte array length: " + new Integer(compressedBytes.length).toString(), this.getClass().getName(), "CompressData");		
		logger.log(Level.FINE, this.getClass().getName() + ": Compressed byte array: " + compressedBytes.toString(), this.getClass().getName(), "CompressData");
		logger.log(Level.INFO, this.getClass().getName() + ": Exiting CompressData method normally", this.getClass().getName(), "CompressData");				
		return compressedBytes;		
		
	}

	/**
	 * Decompress the data in parameter dataByte using gzip.  Return the decompressed data as a string.
	 * If encodingTypeCode is provided, use it to create the returned string; otherwise use the default encoding type.
	 * 
	 * @param dataByte byte[]
	 * @param encodingTypeCode String
	 * @return String decompressedDataString
	 */
	public String decompressData(byte[] dataByte, String encodingTypeCode) throws ServiceBusinessException {
		
		logger.log(Level.INFO, this.getClass().getName() + ": Entering DecompressData method", this.getClass().getName(), "DecompressData");
		logger.log(Level.FINE, this.getClass().getName() + ": Parameter dataByte: " + dataByte.toString(), this.getClass().getName(), "DecompressData");
		logger.log(Level.FINE, this.getClass().getName() + ": Parameter encodingTypeCode: " + encodingTypeCode, this.getClass().getName(), "DecompressData");
		logger.log(Level.FINE, this.getClass().getName() + ": Length of input as bytes before decompress: " + new Integer(dataByte.length).toString(), this.getClass().getName(), "DecompressData");
		
		byte[] decompressedDataBytes = new byte[24000];
		String decompressedDataString = new String();
		
		try {
			ByteArrayOutputStream baos = new ByteArrayOutputStream(24000);
			ByteArrayInputStream bais = new ByteArrayInputStream(dataByte);
			int len = 0;
			InputStream gzipStream = new GZIPInputStream(bais, dataByte.length);
			while((len = gzipStream.read(decompressedDataBytes))> 0){
				baos.write(decompressedDataBytes, 0, len);
			}
			if (encodingTypeCode == null){
				decompressedDataString = baos.toString(); //use the default
			} else {
				decompressedDataString = baos.toString(encodingTypeCode);
			}
		} catch (UnsupportedEncodingException uee){
			//Specifically catching this exception because it does not come with a message - only way to indicate what the problem actually is
			logger.log(Level.INFO, this.getClass().getName()+ ": Exiting DecompressData method with UnsupportedEncodingException: " + uee.getMessage(), this.getClass().getName(), "DecompressData");
			throw new ServiceBusinessException(uee);
		} catch (IOException ioe){
			logger.log(Level.INFO, this.getClass().getName()+ ": Exiting DecompressData method with errors: " + ioe.getMessage(), this.getClass().getName(), "DecompressData");
			throw new ServiceBusinessException(ioe);
		} catch (Exception e){
			logger.log(Level.INFO, this.getClass().getName()+ ": Exiting DecompressData method with errors: " + e.getMessage(), this.getClass().getName(), "DecompressData");
			throw new ServiceBusinessException(e);
		}
		
		logger.log(Level.FINE, this.getClass().getName() + ": Length of input as bytes after decompress: " + new Integer(decompressedDataBytes.length).toString(), this.getClass().getName(), "DecompressData");		
		logger.log(Level.FINE, this.getClass().getName() + ": Decompressed string: " + decompressedDataString, this.getClass().getName(), "DecompressData");
		logger.log(Level.INFO, this.getClass().getName() + ": Exiting DecompressData method normally", this.getClass().getName(), "DecompressData");				
		return decompressedDataString;
	}

}
