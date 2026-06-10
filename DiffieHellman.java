/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cs285project;

import java.math.BigInteger;
import java.security.SecureRandom;

/**
 *
 * @author dana
 */
public class DiffieHellman {
    private BigInteger p;  // the large prime number by using BigInteger class thats going to generate very large numbers
    private BigInteger g;  // the generator value
    private BigInteger privateKey;// random secret number
    private BigInteger publicKey;//number shared with
    private BigInteger sharedSecret; //the final shared secret thats computed after the key exchange
// the constructor for prime p, generator g

    public DiffieHellman(BigInteger p, BigInteger g) {
        this.p = p;
        this.g = g;

        // generating the private key the random 2048 bit number and we used SecureRandom to make it well secured
        SecureRandom random = new SecureRandom();
        this.privateKey = new BigInteger(2048, random);

        // computing the public key that is g^privateKey mod p
        this.publicKey = g.modPow(privateKey, p);
    }
//returning the public key to share which the other party involved

    public BigInteger getPublicKey() {
        return publicKey;
    }
//returning the computed shared secret here

    public BigInteger getSharedSecret() {
        return sharedSecret;
    }
    public void generateSharedSecret(BigInteger otherPublicKey) {
        // here is the sharedSecret which is otherPublicKey^privateKey mod p
        this.sharedSecret = otherPublicKey.modPow(privateKey, p);
    }

    
}
