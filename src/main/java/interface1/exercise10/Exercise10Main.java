package interface1.exercise10;

public class Exercise10Main {
    public static void main(String[] args) {
        String message = "Monkey D Loofy1606";

        System.out.println("Original message: " + message);

        Encryptable aes = new AES();
        String aesEncrypted = aes.encrypt(message);
        aes.decrypt(aesEncrypted);

        Encryptable rsa = new RSA();
        String rsaEncrypted = rsa.encrypt(message);
        rsa.decrypt(rsaEncrypted);
    }
}
