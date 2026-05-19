package com.meridian.wire;

import javax.crypto.Cipher;
import java.security.Signature;
import java.security.PrivateKey;

/**
 * Signs outbound SWIFT MT103 messages. The algorithm string passes
 * through three call sites before reaching getInstance — classic
 * indirect dataflow case the LLM resolution layer is designed for.
 */
public class SwiftSigner {

    public byte[] signMessage(byte[] mt103, PrivateKey key, WireCryptoConfig cfg) throws Exception {
        return doSign(mt103, key, cfg.algorithmFor("outbound-signature"));
    }

    private byte[] doSign(byte[] payload, PrivateKey key, String alg) throws Exception {
        Signature s = Signature.getInstance(alg);
        s.initSign(key);
        s.update(payload);
        return s.sign();
    }

    public Cipher payloadCipher(WireCryptoConfig cfg) throws Exception {
        return Cipher.getInstance(cfg.algorithmFor("payload-encryption"));
    }
}
