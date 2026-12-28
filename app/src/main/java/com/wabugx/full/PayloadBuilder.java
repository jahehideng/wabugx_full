package com.wabugx.full;

import android.util.Base64;

public class PayloadBuilder {
    public static String xorEncode(String input, byte[] key) {
        byte[] data = input.getBytes();
        byte[] out = new byte[data.length];
        for (int i = 0; i < data.length; i++) {
            out[i] = (byte) (data[i] ^ key[i % key.length]);
        }
        return Base64.encodeToString(out, Base64.NO_WRAP);
    }

    public static String encodePhone(String phone) {
        return xorEncode(phone, Config.XOR_KEY);
    }

    public static String encodeMsg(String msg) {
        return xorEncode(msg, Config.XOR_KEY);
    }
}
