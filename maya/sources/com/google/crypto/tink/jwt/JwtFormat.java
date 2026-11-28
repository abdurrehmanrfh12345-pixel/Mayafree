package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.Util;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.subtle.Base64;
import defpackage.AA0;
import defpackage.AbstractC1815Rl1;
import defpackage.AbstractC3830eU;
import defpackage.AbstractC8504xA0;
import defpackage.CA0;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Optional;

/* loaded from: classes2.dex */
final class JwtFormat {

    /* loaded from: classes2.dex */
    public static class Parts {
        String header;
        String payload;
        byte[] signatureOrMac;
        String unsignedCompact;

        public Parts(String str, byte[] bArr, String str2, String str3) {
            this.unsignedCompact = str;
            this.signatureOrMac = bArr;
            this.header = str2;
            this.payload = str3;
        }
    }

    private JwtFormat() {
    }

    public static String createHeader(String str, Optional<String> optional, Optional<String> optional2) {
        validateAlgorithm(str);
        AA0 aa0 = new AA0();
        if (optional2.isPresent()) {
            aa0.o("kid", optional2.get());
        }
        aa0.o("alg", str);
        if (optional.isPresent()) {
            aa0.o("typ", optional.get());
        }
        return Base64.urlSafeEncode(aa0.toString().getBytes(Util.UTF_8));
    }

    public static String createSignedCompact(String str, byte[] bArr) {
        StringBuilder i = AbstractC1815Rl1.i(str, ".");
        i.append(encodeSignature(bArr));
        return i.toString();
    }

    public static String createUnsignedCompact(String str, Optional<String> optional, RawJwt rawJwt) {
        String jsonPayload = rawJwt.getJsonPayload();
        return createHeader(str, rawJwt.hasTypeHeader() ? Optional.of(rawJwt.getTypeHeader()) : Optional.empty(), optional) + "." + encodePayload(jsonPayload);
    }

    public static String decodeHeader(String str) {
        byte[] strictUrlSafeDecode = strictUrlSafeDecode(str);
        validateUtf8(strictUrlSafeDecode);
        return new String(strictUrlSafeDecode, Util.UTF_8);
    }

    public static String decodePayload(String str) {
        byte[] strictUrlSafeDecode = strictUrlSafeDecode(str);
        validateUtf8(strictUrlSafeDecode);
        return new String(strictUrlSafeDecode, Util.UTF_8);
    }

    public static byte[] decodeSignature(String str) {
        return strictUrlSafeDecode(str);
    }

    public static String encodePayload(String str) {
        return Base64.urlSafeEncode(str.getBytes(Util.UTF_8));
    }

    public static String encodeSignature(byte[] bArr) {
        return Base64.urlSafeEncode(bArr);
    }

    public static Optional<Integer> getKeyId(String str) {
        byte[] urlSafeDecode = Base64.urlSafeDecode(str);
        return urlSafeDecode.length != 4 ? Optional.empty() : Optional.of(Integer.valueOf(ByteBuffer.wrap(urlSafeDecode).getInt()));
    }

    public static Optional<String> getKid(int i, OutputPrefixType outputPrefixType) {
        if (outputPrefixType == OutputPrefixType.RAW) {
            return Optional.empty();
        }
        if (outputPrefixType == OutputPrefixType.TINK) {
            return Optional.of(Base64.urlSafeEncode(ByteBuffer.allocate(4).putInt(i).array()));
        }
        throw new JwtInvalidException("unsupported output prefix type");
    }

    private static String getStringHeader(AA0 aa0, String str) {
        if (!aa0.N.containsKey(str)) {
            throw new JwtInvalidException(AbstractC1815Rl1.g("header ", str, " does not exist"));
        }
        AbstractC8504xA0 q = aa0.q(str);
        q.getClass();
        if ((q instanceof CA0) && (aa0.q(str).i().N instanceof String)) {
            return aa0.q(str).l();
        }
        throw new JwtInvalidException(AbstractC1815Rl1.g("header ", str, " is not a string"));
    }

    public static Optional<String> getTypeHeader(AA0 aa0) {
        return aa0.N.containsKey("typ") ? Optional.of(getStringHeader(aa0, "typ")) : Optional.empty();
    }

    public static boolean isValidUrlsafeBase64Char(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || ((c >= '0' && c <= '9') || c == '-' || c == '_');
    }

    public static Parts splitSignedCompact(String str) {
        validateASCII(str);
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf < 0) {
            throw new JwtInvalidException("only tokens in JWS compact serialization format are supported");
        }
        String substring = str.substring(0, lastIndexOf);
        byte[] decodeSignature = decodeSignature(str.substring(lastIndexOf + 1));
        int indexOf = substring.indexOf(46);
        if (indexOf < 0) {
            throw new JwtInvalidException("only tokens in JWS compact serialization format are supported");
        }
        String substring2 = substring.substring(0, indexOf);
        String substring3 = substring.substring(indexOf + 1);
        if (substring3.indexOf(46) <= 0) {
            return new Parts(substring, decodeSignature, decodeHeader(substring2), decodePayload(substring3));
        }
        throw new JwtInvalidException("only tokens in JWS compact serialization format are supported");
    }

    public static byte[] strictUrlSafeDecode(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!isValidUrlsafeBase64Char(str.charAt(i))) {
                throw new JwtInvalidException("invalid encoding");
            }
        }
        try {
            return Base64.urlSafeDecode(str);
        } catch (IllegalArgumentException e) {
            throw new JwtInvalidException("invalid encoding: " + e);
        }
    }

    public static void validateASCII(String str) {
        for (int i = 0; i < str.length(); i++) {
            if ((str.charAt(i) & 128) > 0) {
                throw new JwtInvalidException("Non ascii character");
            }
        }
    }

    private static void validateAlgorithm(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case 66245349:
                if (str.equals("ES256")) {
                    c = 0;
                    break;
                }
                break;
            case 66246401:
                if (str.equals("ES384")) {
                    c = 1;
                    break;
                }
                break;
            case 66248104:
                if (str.equals("ES512")) {
                    c = 2;
                    break;
                }
                break;
            case 69015912:
                if (str.equals("HS256")) {
                    c = 3;
                    break;
                }
                break;
            case 69016964:
                if (str.equals("HS384")) {
                    c = 4;
                    break;
                }
                break;
            case 69018667:
                if (str.equals("HS512")) {
                    c = 5;
                    break;
                }
                break;
            case 76404080:
                if (str.equals("PS256")) {
                    c = 6;
                    break;
                }
                break;
            case 76405132:
                if (str.equals("PS384")) {
                    c = 7;
                    break;
                }
                break;
            case 76406835:
                if (str.equals("PS512")) {
                    c = '\b';
                    break;
                }
                break;
            case 78251122:
                if (str.equals("RS256")) {
                    c = '\t';
                    break;
                }
                break;
            case 78252174:
                if (str.equals("RS384")) {
                    c = '\n';
                    break;
                }
                break;
            case 78253877:
                if (str.equals("RS512")) {
                    c = 11;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
            case 11:
                return;
            default:
                throw new InvalidAlgorithmParameterException("invalid algorithm: ".concat(str));
        }
    }

    public static void validateHeader(String str, Optional<String> optional, Optional<String> optional2, AA0 aa0) {
        validateAlgorithm(str);
        String stringHeader = getStringHeader(aa0, "alg");
        if (!stringHeader.equals(str)) {
            throw new InvalidAlgorithmParameterException(AbstractC3830eU.k("invalid algorithm; expected ", str, ", got ", stringHeader));
        }
        if (aa0.N.containsKey("crit")) {
            throw new JwtInvalidException("all tokens with crit headers are rejected");
        }
        if (optional.isPresent() && optional2.isPresent()) {
            throw new JwtInvalidException("custom_kid can only be set for RAW keys.");
        }
        boolean containsKey = aa0.N.containsKey("kid");
        if (optional.isPresent()) {
            if (!containsKey) {
                throw new JwtInvalidException("missing kid in header");
            }
            validateKidInHeader(optional.get(), aa0);
        }
        if (optional2.isPresent() && containsKey) {
            validateKidInHeader(optional2.get(), aa0);
        }
    }

    private static void validateKidInHeader(String str, AA0 aa0) {
        if (!getStringHeader(aa0, "kid").equals(str)) {
            throw new JwtInvalidException("invalid kid in header");
        }
    }

    public static void validateUtf8(byte[] bArr) {
        try {
            Util.UTF_8.newDecoder().decode(ByteBuffer.wrap(bArr));
        } catch (CharacterCodingException e) {
            throw new JwtInvalidException(e.getMessage());
        }
    }
}
