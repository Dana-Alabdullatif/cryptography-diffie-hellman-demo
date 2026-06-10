/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cs285project;

import java.math.BigInteger;
import java.security.SecureRandom;
import java.util.Scanner;

/**
 *
 * @author dana
 */
public class CS285Project {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Implementing try-catch to avoid unexpected errors and to displays a message of what or where it went wrong
        try {
            // Step 1: generating large prime p
            SecureRandom random = new SecureRandom();
            // we used probablePrime to generate large prime automatically
            BigInteger p = BigInteger.probablePrime(2048, random);

            // Step 2: choosed generator g , we picked 2  because its commonly used and safe in DH
            BigInteger g = BigInteger.valueOf(2);

            System.out.println("Large Prime (p): " + p);
            System.out.println("Generator (g): " + g);

            // Step 3: creating Alice and Bob, which we have named Joury and Dana
            DiffieHellman joury = new DiffieHellman(p, g);
            DiffieHellman dana = new DiffieHellman(p, g);

            // Step 4 : here we need their public keys to exchange them
            BigInteger jouryPublicKey = joury.getPublicKey();
            BigInteger danaPublicKey = dana.getPublicKey();

            System.out.println("\nJoury Public Key: " + jouryPublicKey);
            System.out.println("Dana Public Key: " + danaPublicKey);

            // Step 5: generating the shared secret by using the method in DiffieHellman class
            joury.generateSharedSecret(danaPublicKey);
            dana.generateSharedSecret(jouryPublicKey);

            BigInteger jourySharedSecret = joury.getSharedSecret();
            BigInteger danaSharedSecret = dana.getSharedSecret();

            System.out.println("\nJoury Shared Secret: " + jourySharedSecret);
            System.out.println("Dana Shared Secret: " + danaSharedSecret);

            // Step 6:here we are checking that they are equal to make sure that the DiffieHellman exchange is working  and to convert the Shared secert and if not then there is something wrong within the implementation
            System.out.println("\nAre the Shared secert equal?");
            if (jourySharedSecret.equals(danaSharedSecret)) {
                System.out.println("Shared secert are equal! ");
                // Converting shared secret to String to use as XOR key
                String sharedKey = jourySharedSecret.toString();

                //Here we are displaying how the encryption and decryption is happening by the shared key
                encryptAndDecryptWithSharedSecret(sharedKey);
            } else {
                System.out.println("ERROR! \nShared secert aren't equal");
            }

        } catch (Exception e) {
            //Getting the message where/what it went wrong
            System.out.println(e.getMessage());
        }
    }

    //XOR encrypt and decrypt method
    public static String xorCipher(String message, String key) {
        String output = ""; // Initialize an empty string to store the encrypted or decrypted result

        for (int i = 0; i < message.length(); i++) { // For Loop through each character of the message
            char messageChar = message.charAt(i);          // Take each and everyone of the characters from the message
            char keyCharacter = key.charAt(i % key.length());
            /*Take one character from the key to encrypt this message character ,we used i % key.length() so the key repeats
            if the message is longer than the key*/
            char encryptedCharacter = (char) (messageChar ^ keyCharacter);
            /* Take a character from the corresponding key (repeat the key if it's shorter than the message) 
            then XOR the message character with the key character by it checking for both corresponding numbers in the ASCII code then converting it to binary numbers 
            to xor them and with that result it then casts it to char */
            output += encryptedCharacter;          // Adding the resulting character to the output string
        }

        return output; // Returning the final encrypted or decrypted message
    }

// Method to encrypt and decrypt a message using the shared secret
    public static void encryptAndDecryptWithSharedSecret(String sharedSecret) {
// Message to send by using Scanner to make it more interactive and not hard coded
        Scanner input = new Scanner(System.in);
        String message = "";
        //This is to make sure that the user enters some type of message, not having an empty string
        boolean flag = true;
        while (flag) {
            try {
                System.out.println("\nEnter your message: ");
                message = input.nextLine();

                // checking if the message in empty or not
                if (message.isEmpty()) {
                    throw new IllegalArgumentException("Please Enter your Message!");
                }
                flag = false;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        }

        //  encrypting message using XORcipher method
        String encryptedMessage = xorCipher(message, sharedSecret);

        // decrypting message using XORcipher method
        String decryptedMessage = xorCipher(encryptedMessage, sharedSecret);

        // printing the outcome
        System.out.println("\nJoury's original message:  " + message);
        System.out.println("Encrypted message: " + encryptedMessage);
        System.out.println("Encrypted message in HexaDecimal: " + encryptInHex(encryptedMessage));
        System.out.println("Decrypted message: " + decryptedMessage);
    }
//In terms of creativity encrypting in hexadecimal seemed intersting to implement

    public static String encryptInHex(String encryptedMessage) {
        String encryptedInHex = "";
        for (int i = 0; i < encryptedMessage.length(); i++) {
            encryptedInHex += String.format("%02x", (int) encryptedMessage.charAt(i));/*Here we are converting each character to hexa by %02x which means 02 is when there is a one digit number make it two 
            and for x it meas convert it to hexa then we cast the character to get a ASCII value, combining them togther taking the ASCII value convert it to a hex */
        }
        return encryptedInHex;
    }
}
