package tools;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.xml.bind.DatatypeConverter;

public class PassWordTool {

		//public static final String KEY = "Sirpla%224489119";
		
	    public static SecureRandom sr = new SecureRandom();

	    public static String encript="V/Ym3YHL47HhwzKav9gFng==";
	    
//	    public static String encriptar(String clave, byte[] iv, String value) {
//	        try {
//	            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
//	            SecretKeySpec sks = new SecretKeySpec(clave.getBytes("UTF-8"), "AES");
//	            cipher.init(Cipher.ENCRYPT_MODE, sks, new IvParameterSpec(iv));
//
//	            byte[] encriptado = cipher.doFinal(value.getBytes());
//	            return DatatypeConverter.printBase64Binary(encriptado);
//	        } catch (Exception e) {
//	            e.printStackTrace();
//	        }
//	        return null;
//	    }

//	    public static String decriptar(String clave, byte[] iv, String encriptado) {
//	        try {
//	            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
//	            SecretKeySpec sks = new SecretKeySpec(clave.getBytes("UTF-8"), "AES");
//	            cipher.init(Cipher.DECRYPT_MODE, sks, new IvParameterSpec(iv));
//
//	            byte[] dec = cipher.doFinal(DatatypeConverter.parseBase64Binary(encriptado));
//	            return new String(dec);
//	        } catch (Exception ex) {
//	            ex.printStackTrace();
//	        }
//	        return null;
//	    }
	    
	    public byte[] encryptMessage(byte[] message, byte[] keyBytes)
	    		  throws InvalidKeyException, NoSuchPaddingException, NoSuchAlgorithmException, 
	    		    BadPaddingException, IllegalBlockSizeException {
	    		 
	    		    Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
	    		    SecretKey secretKey = new SecretKeySpec(keyBytes, "AES");
	    		    cipher.init(Cipher.ENCRYPT_MODE, secretKey);
	    		    return cipher.doFinal(message);
	    		}

	   
	
	    public byte[] decryptMessage(byte[] encryptedMessage, byte[] keyBytes) 
	    		  throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, 
	    		    BadPaddingException, IllegalBlockSizeException {
	    		 
	    		    Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
	    		    SecretKey secretKey = new SecretKeySpec(keyBytes, "AES");
	    		    cipher.init(Cipher.DECRYPT_MODE, secretKey);
	    		    return cipher.doFinal(encryptedMessage);
	    		}
	
	public PassWordTool() {
		// TODO Auto-generated constructor stub
	}

	
//	 public static void main(String[] args) {
//	        String clave = "Sirpla%224489119"; // 128 bit
//	        byte[] iv = new byte[16];
//	        sr.nextBytes(iv);
//	        String encriptado = encryptMessage("123456", clave);
//	        System.out.println(String.format("encriptado: %s", encriptado));
//	        System.out.println(decriptar(clave, iv, encript));
//	    }
//	
}
