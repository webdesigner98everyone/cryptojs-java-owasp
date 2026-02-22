package com.luis.crypto;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/decrypt")
public class AesDecryptServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        out.println("<html><body>");
        out.println("<h2>🔓 AES Descriptador CryptoJS → Java</h2>");
        
        try {
            // ←←← CAMBIA ESTOS 3 VALORES ←←←
            String ciphertextB64 = "TPYtrUImGk6C7iKo+lvZ/NG5YXBZLT0dylBnXlRJ79Y=";  // COPIAR DEL HTML
            String keyB64 		 = "Y2xhdmUxMjM0NTY3ODkwMQ==";   // COPIAR DEL HTML  
            String ivB64         = "aXYxMjM0NTY3ODkwMTIzNA=="; // COPIAR DEL HTML
            
            // Decodificar Base64
            byte[] keyBytes = Base64.getDecoder().decode(keyB64);
            byte[] ivBytes  = Base64.getDecoder().decode(ivB64);
            byte[] cipherBytes = Base64.getDecoder().decode(ciphertextB64);
            
            // Configurar AES
            SecretKeySpec keySpec = new SecretKeySpec(keyBytes, "AES");
            IvParameterSpec ivSpec = new IvParameterSpec(ivBytes);
            
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, keySpec, ivSpec);
            
            byte[] decrypted = cipher.doFinal(cipherBytes);
            String textoPlano = new String(decrypted, "UTF-8");
            
            out.println("<h3>✅ ÉXITO</h3>");
            out.println("<p><b>Original:</b> " + textoPlano + "</p>");
            
        } catch (Exception e) {
            out.println("<h3>❌ Error: " + e.getMessage() + "</h3>");
            out.println("<pre>" + e.toString() + "</pre>");
        }
        
        out.println("</body></html>");
    }
}
