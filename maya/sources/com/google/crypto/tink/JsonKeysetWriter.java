package com.google.crypto.tink;

import com.google.crypto.tink.proto.EncryptedKeyset;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.proto.KeysetInfo;
import com.google.crypto.tink.subtle.Base64;
import defpackage.AA0;
import defpackage.BA0;
import defpackage.C7254sA0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class JsonKeysetWriter implements KeysetWriter {
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final OutputStream outputStream;

    private JsonKeysetWriter(OutputStream outputStream) {
        this.outputStream = outputStream;
    }

    private AA0 toJson(Keyset keyset) {
        AA0 aa0 = new AA0();
        aa0.n("primaryKeyId", Long.valueOf(toUnsignedLong(keyset.getPrimaryKeyId())));
        C7254sA0 c7254sA0 = new C7254sA0();
        Iterator<Keyset.Key> it = keyset.getKeyList().iterator();
        while (it.hasNext()) {
            c7254sA0.m(toJson(it.next()));
        }
        aa0.m("key", c7254sA0);
        return aa0;
    }

    private long toUnsignedLong(int i) {
        return i & 4294967295L;
    }

    @Deprecated
    public static KeysetWriter withFile(File file) {
        return withOutputStream(new FileOutputStream(file));
    }

    public static KeysetWriter withOutputStream(OutputStream outputStream) {
        return new JsonKeysetWriter(outputStream);
    }

    @Deprecated
    public static KeysetWriter withPath(String str) {
        return withOutputStream(new FileOutputStream(new File(str)));
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void write(Keyset keyset) {
        try {
            try {
                OutputStream outputStream = this.outputStream;
                String abstractC8504xA0 = toJson(keyset).toString();
                Charset charset = UTF_8;
                outputStream.write(abstractC8504xA0.getBytes(charset));
                this.outputStream.write(System.lineSeparator().getBytes(charset));
            } catch (BA0 e) {
                throw new IOException(e);
            }
        } finally {
            this.outputStream.close();
        }
    }

    @Deprecated
    public static KeysetWriter withPath(Path path) {
        return withOutputStream(new FileOutputStream(path.toFile()));
    }

    private AA0 toJson(Keyset.Key key) {
        AA0 aa0 = new AA0();
        aa0.m("keyData", toJson(key.getKeyData()));
        aa0.o("status", key.getStatus().name());
        aa0.n("keyId", Long.valueOf(toUnsignedLong(key.getKeyId())));
        aa0.o("outputPrefixType", key.getOutputPrefixType().name());
        return aa0;
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void write(EncryptedKeyset encryptedKeyset) {
        OutputStream outputStream = this.outputStream;
        String abstractC8504xA0 = toJson(encryptedKeyset).toString();
        Charset charset = UTF_8;
        outputStream.write(abstractC8504xA0.getBytes(charset));
        this.outputStream.write(System.lineSeparator().getBytes(charset));
        this.outputStream.close();
    }

    private AA0 toJson(KeyData keyData) {
        AA0 aa0 = new AA0();
        aa0.o("typeUrl", keyData.getTypeUrl());
        aa0.o("value", Base64.encode(keyData.getValue().toByteArray()));
        aa0.o("keyMaterialType", keyData.getKeyMaterialType().name());
        return aa0;
    }

    private AA0 toJson(EncryptedKeyset encryptedKeyset) {
        AA0 aa0 = new AA0();
        aa0.o("encryptedKeyset", Base64.encode(encryptedKeyset.getEncryptedKeyset().toByteArray()));
        aa0.m("keysetInfo", toJson(encryptedKeyset.getKeysetInfo()));
        return aa0;
    }

    private AA0 toJson(KeysetInfo keysetInfo) {
        AA0 aa0 = new AA0();
        aa0.n("primaryKeyId", Long.valueOf(toUnsignedLong(keysetInfo.getPrimaryKeyId())));
        C7254sA0 c7254sA0 = new C7254sA0();
        Iterator<KeysetInfo.KeyInfo> it = keysetInfo.getKeyInfoList().iterator();
        while (it.hasNext()) {
            c7254sA0.m(toJson(it.next()));
        }
        aa0.m("keyInfo", c7254sA0);
        return aa0;
    }

    private AA0 toJson(KeysetInfo.KeyInfo keyInfo) {
        AA0 aa0 = new AA0();
        aa0.o("typeUrl", keyInfo.getTypeUrl());
        aa0.o("status", keyInfo.getStatus().name());
        aa0.n("keyId", Long.valueOf(toUnsignedLong(keyInfo.getKeyId())));
        aa0.o("outputPrefixType", keyInfo.getOutputPrefixType().name());
        return aa0;
    }
}
