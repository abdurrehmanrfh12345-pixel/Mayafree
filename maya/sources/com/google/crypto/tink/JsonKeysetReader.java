package com.google.crypto.tink;

import com.google.crypto.tink.internal.JsonParser;
import com.google.crypto.tink.proto.EncryptedKeyset;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.KeyStatusType;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.KeysetInfo;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.subtle.Base64;
import defpackage.AA0;
import defpackage.AbstractC8504xA0;
import defpackage.BA0;
import defpackage.C4038fJ0;
import defpackage.C7254sA0;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.Path;

/* loaded from: classes2.dex */
public final class JsonKeysetReader implements KeysetReader {
    private static final long MAX_KEY_ID = 4294967295L;
    private static final long MIN_KEY_ID = -2147483648L;
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final InputStream inputStream;
    private boolean urlSafeBase64 = false;

    private JsonKeysetReader(InputStream inputStream) {
        this.inputStream = inputStream;
    }

    private EncryptedKeyset encryptedKeysetFromJson(AA0 aa0) {
        validateEncryptedKeyset(aa0);
        byte[] urlSafeDecode = this.urlSafeBase64 ? Base64.urlSafeDecode(aa0.q("encryptedKeyset").l()) : Base64.decode(aa0.q("encryptedKeyset").l());
        return aa0.N.containsKey("keysetInfo") ? EncryptedKeyset.newBuilder().setEncryptedKeyset(ByteString.copyFrom(urlSafeDecode)).setKeysetInfo(keysetInfoFromJson((AA0) aa0.N.get("keysetInfo"))).build() : EncryptedKeyset.newBuilder().setEncryptedKeyset(ByteString.copyFrom(urlSafeDecode)).build();
    }

    private static int getKeyId(AbstractC8504xA0 abstractC8504xA0) {
        try {
            long parsedNumberAsLongOrThrow = JsonParser.getParsedNumberAsLongOrThrow(abstractC8504xA0);
            if (parsedNumberAsLongOrThrow > MAX_KEY_ID || parsedNumberAsLongOrThrow < MIN_KEY_ID) {
                throw new IOException("invalid key id");
            }
            return (int) abstractC8504xA0.j();
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    private static KeyData.KeyMaterialType getKeyMaterialType(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1881281466:
                if (str.equals("REMOTE")) {
                    c = 0;
                    break;
                }
                break;
            case -1609477353:
                if (str.equals("SYMMETRIC")) {
                    c = 1;
                    break;
                }
                break;
            case 249237018:
                if (str.equals("ASYMMETRIC_PRIVATE")) {
                    c = 2;
                    break;
                }
                break;
            case 1534613202:
                if (str.equals("ASYMMETRIC_PUBLIC")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return KeyData.KeyMaterialType.REMOTE;
            case 1:
                return KeyData.KeyMaterialType.SYMMETRIC;
            case 2:
                return KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE;
            case 3:
                return KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC;
            default:
                throw new RuntimeException("unknown key material type: ".concat(str));
        }
    }

    private static OutputPrefixType getOutputPrefixType(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -2053249079:
                if (str.equals("LEGACY")) {
                    c = 0;
                    break;
                }
                break;
            case 80904:
                if (str.equals("RAW")) {
                    c = 1;
                    break;
                }
                break;
            case 2575090:
                if (str.equals("TINK")) {
                    c = 2;
                    break;
                }
                break;
            case 1761684556:
                if (str.equals("CRUNCHY")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return OutputPrefixType.LEGACY;
            case 1:
                return OutputPrefixType.RAW;
            case 2:
                return OutputPrefixType.TINK;
            case 3:
                return OutputPrefixType.CRUNCHY;
            default:
                throw new RuntimeException("unknown output prefix type: ".concat(str));
        }
    }

    private static KeyStatusType getStatus(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -891611359:
                if (str.equals("ENABLED")) {
                    c = 0;
                    break;
                }
                break;
            case 478389753:
                if (str.equals("DESTROYED")) {
                    c = 1;
                    break;
                }
                break;
            case 1053567612:
                if (str.equals("DISABLED")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return KeyStatusType.ENABLED;
            case 1:
                return KeyStatusType.DESTROYED;
            case 2:
                return KeyStatusType.DISABLED;
            default:
                throw new RuntimeException("unknown status: ".concat(str));
        }
    }

    private KeyData keyDataFromJson(AA0 aa0) {
        validateKeyData(aa0);
        return KeyData.newBuilder().setTypeUrl(aa0.q("typeUrl").l()).setValue(ByteString.copyFrom(this.urlSafeBase64 ? Base64.urlSafeDecode(aa0.q("value").l()) : Base64.decode(aa0.q("value").l()))).setKeyMaterialType(getKeyMaterialType(aa0.q("keyMaterialType").l())).build();
    }

    private Keyset.Key keyFromJson(AA0 aa0) {
        validateKey(aa0);
        return Keyset.Key.newBuilder().setStatus(getStatus(aa0.q("status").l())).setKeyId(getKeyId(aa0.q("keyId"))).setOutputPrefixType(getOutputPrefixType(aa0.q("outputPrefixType").l())).setKeyData(keyDataFromJson((AA0) aa0.N.get("keyData"))).build();
    }

    private static KeysetInfo.KeyInfo keyInfoFromJson(AA0 aa0) {
        return KeysetInfo.KeyInfo.newBuilder().setStatus(getStatus(aa0.q("status").l())).setKeyId(getKeyId(aa0.q("keyId"))).setOutputPrefixType(getOutputPrefixType(aa0.q("outputPrefixType").l())).setTypeUrl(aa0.q("typeUrl").l()).build();
    }

    private Keyset keysetFromJson(AA0 aa0) {
        validateKeyset(aa0);
        Keyset.Builder newBuilder = Keyset.newBuilder();
        if (aa0.N.containsKey("primaryKeyId")) {
            newBuilder.setPrimaryKeyId(getKeyId(aa0.q("primaryKeyId")));
        }
        C7254sA0 c7254sA0 = (C7254sA0) aa0.N.get("key");
        for (int i = 0; i < c7254sA0.N.size(); i++) {
            newBuilder.addKey(keyFromJson(c7254sA0.o(i).h()));
        }
        return newBuilder.build();
    }

    private static KeysetInfo keysetInfoFromJson(AA0 aa0) {
        KeysetInfo.Builder newBuilder = KeysetInfo.newBuilder();
        if (aa0.N.containsKey("primaryKeyId")) {
            newBuilder.setPrimaryKeyId(getKeyId(aa0.q("primaryKeyId")));
        }
        C4038fJ0 c4038fJ0 = aa0.N;
        if (c4038fJ0.containsKey("keyInfo")) {
            C7254sA0 c7254sA0 = (C7254sA0) c4038fJ0.get("keyInfo");
            for (int i = 0; i < c7254sA0.N.size(); i++) {
                newBuilder.addKeyInfo(keyInfoFromJson(c7254sA0.o(i).h()));
            }
        }
        return newBuilder.build();
    }

    private static void validateEncryptedKeyset(AA0 aa0) {
        if (!aa0.N.containsKey("encryptedKeyset")) {
            throw new RuntimeException("invalid encrypted keyset");
        }
    }

    private static void validateKey(AA0 aa0) {
        if (aa0.N.containsKey("keyData")) {
            C4038fJ0 c4038fJ0 = aa0.N;
            if (c4038fJ0.containsKey("status") && c4038fJ0.containsKey("keyId") && c4038fJ0.containsKey("outputPrefixType")) {
                return;
            }
        }
        throw new RuntimeException("invalid key");
    }

    private static void validateKeyData(AA0 aa0) {
        if (aa0.N.containsKey("typeUrl")) {
            C4038fJ0 c4038fJ0 = aa0.N;
            if (c4038fJ0.containsKey("value") && c4038fJ0.containsKey("keyMaterialType")) {
                return;
            }
        }
        throw new RuntimeException("invalid keyData");
    }

    private static void validateKeyset(AA0 aa0) {
        if (!aa0.N.containsKey("key") || ((C7254sA0) aa0.N.get("key")).N.size() == 0) {
            throw new RuntimeException("invalid keyset");
        }
    }

    public static JsonKeysetReader withBytes(byte[] bArr) {
        return new JsonKeysetReader(new ByteArrayInputStream(bArr));
    }

    @Deprecated
    public static JsonKeysetReader withFile(File file) {
        return withInputStream(new FileInputStream(file));
    }

    public static JsonKeysetReader withInputStream(InputStream inputStream) {
        return new JsonKeysetReader(inputStream);
    }

    @Deprecated
    public static JsonKeysetReader withJsonObject(Object obj) {
        return withString(obj.toString());
    }

    @Deprecated
    public static JsonKeysetReader withPath(String str) {
        return withInputStream(new FileInputStream(new File(str)));
    }

    public static JsonKeysetReader withString(String str) {
        return new JsonKeysetReader(new ByteArrayInputStream(str.getBytes(UTF_8)));
    }

    @Override // com.google.crypto.tink.KeysetReader
    public Keyset read() {
        try {
            try {
                return keysetFromJson(JsonParser.parse(new String(Util.readAll(this.inputStream), UTF_8)).h());
            } finally {
                InputStream inputStream = this.inputStream;
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        } catch (BA0 | IllegalStateException e) {
            throw new IOException(e);
        }
    }

    @Override // com.google.crypto.tink.KeysetReader
    public EncryptedKeyset readEncrypted() {
        try {
            try {
                return encryptedKeysetFromJson(JsonParser.parse(new String(Util.readAll(this.inputStream), UTF_8)).h());
            } finally {
                InputStream inputStream = this.inputStream;
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        } catch (BA0 | IllegalStateException e) {
            throw new IOException(e);
        }
    }

    public JsonKeysetReader withUrlSafeBase64() {
        this.urlSafeBase64 = true;
        return this;
    }

    @Deprecated
    public static JsonKeysetReader withPath(Path path) {
        return withInputStream(new FileInputStream(path.toFile()));
    }
}
