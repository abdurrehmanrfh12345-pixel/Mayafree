package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.KeysetHandle;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.ProtoKeySerialization;
import com.google.crypto.tink.proto.JwtEcdsaAlgorithm;
import com.google.crypto.tink.proto.JwtEcdsaPublicKey;
import com.google.crypto.tink.proto.JwtRsaSsaPkcs1Algorithm;
import com.google.crypto.tink.proto.JwtRsaSsaPkcs1PublicKey;
import com.google.crypto.tink.proto.JwtRsaSsaPssAlgorithm;
import com.google.crypto.tink.proto.JwtRsaSsaPssPublicKey;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.OutputPrefixType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.subtle.Base64;
import com.google.crypto.tink.tinkkey.KeyAccess;
import defpackage.AA0;
import defpackage.AbstractC1815Rl1;
import defpackage.AbstractC3830eU;
import defpackage.AbstractC5894mj;
import defpackage.AbstractC8504xA0;
import defpackage.BA0;
import defpackage.C4038fJ0;
import defpackage.C7254sA0;
import defpackage.CA0;
import defpackage.DA0;
import defpackage.V03;
import java.io.StringReader;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Optional;
import javax.annotation.Nullable;

/* loaded from: classes2.dex */
public final class JwkSetConverter {
    private static final String JWT_ECDSA_PUBLIC_KEY_URL = "type.googleapis.com/google.crypto.tink.JwtEcdsaPublicKey";
    private static final String JWT_RSA_SSA_PKCS1_PUBLIC_KEY_URL = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey";
    private static final String JWT_RSA_SSA_PSS_PUBLIC_KEY_URL = "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey";

    /* renamed from: com.google.crypto.tink.jwt.JwkSetConverter$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm;
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm;
        static final /* synthetic */ int[] $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm;

        static {
            int[] iArr = new int[JwtRsaSsaPssAlgorithm.values().length];
            $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm = iArr;
            try {
                iArr[JwtRsaSsaPssAlgorithm.PS256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm[JwtRsaSsaPssAlgorithm.PS384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm[JwtRsaSsaPssAlgorithm.PS512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[JwtRsaSsaPkcs1Algorithm.values().length];
            $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm = iArr2;
            try {
                iArr2[JwtRsaSsaPkcs1Algorithm.RS256.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm[JwtRsaSsaPkcs1Algorithm.RS384.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm[JwtRsaSsaPkcs1Algorithm.RS512.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[JwtEcdsaAlgorithm.values().length];
            $SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm = iArr3;
            try {
                iArr3[JwtEcdsaAlgorithm.ES256.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm[JwtEcdsaAlgorithm.ES384.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm[JwtEcdsaAlgorithm.ES512.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    private JwkSetConverter() {
    }

    private static AA0 convertJwtEcdsaKey(ProtoKeySerialization protoKeySerialization) {
        String str;
        String str2;
        try {
            JwtEcdsaPublicKey parseFrom = JwtEcdsaPublicKey.parseFrom(protoKeySerialization.getValue(), ExtensionRegistryLite.getEmptyRegistry());
            int i = AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$JwtEcdsaAlgorithm[parseFrom.getAlgorithm().ordinal()];
            if (i == 1) {
                str = "ES256";
                str2 = "P-256";
            } else if (i == 2) {
                str = "ES384";
                str2 = "P-384";
            } else {
                if (i != 3) {
                    throw new GeneralSecurityException("unknown algorithm");
                }
                str = "ES512";
                str2 = "P-521";
            }
            AA0 aa0 = new AA0();
            aa0.o("kty", "EC");
            aa0.o("crv", str2);
            aa0.o("x", Base64.urlSafeEncode(parseFrom.getX().toByteArray()));
            aa0.o("y", Base64.urlSafeEncode(parseFrom.getY().toByteArray()));
            aa0.o("use", "sig");
            aa0.o("alg", str);
            C7254sA0 c7254sA0 = new C7254sA0();
            c7254sA0.n("verify");
            aa0.m("key_ops", c7254sA0);
            Optional<String> kid = getKid(protoKeySerialization.getIdRequirementOrNull());
            if (kid.isPresent()) {
                aa0.o("kid", kid.get());
            } else if (parseFrom.hasCustomKid()) {
                aa0.o("kid", parseFrom.getCustomKid().getValue());
            }
            return aa0;
        } catch (InvalidProtocolBufferException e) {
            throw new GeneralSecurityException("failed to parse value as JwtEcdsaPublicKey proto", e);
        }
    }

    private static AA0 convertJwtRsaSsaPkcs1(ProtoKeySerialization protoKeySerialization) {
        String str;
        try {
            JwtRsaSsaPkcs1PublicKey parseFrom = JwtRsaSsaPkcs1PublicKey.parseFrom(protoKeySerialization.getValue(), ExtensionRegistryLite.getEmptyRegistry());
            int i = AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPkcs1Algorithm[parseFrom.getAlgorithm().ordinal()];
            if (i == 1) {
                str = "RS256";
            } else if (i == 2) {
                str = "RS384";
            } else {
                if (i != 3) {
                    throw new GeneralSecurityException("unknown algorithm");
                }
                str = "RS512";
            }
            AA0 aa0 = new AA0();
            aa0.o("kty", "RSA");
            aa0.o("n", Base64.urlSafeEncode(parseFrom.getN().toByteArray()));
            aa0.o("e", Base64.urlSafeEncode(parseFrom.getE().toByteArray()));
            aa0.o("use", "sig");
            aa0.o("alg", str);
            C7254sA0 c7254sA0 = new C7254sA0();
            c7254sA0.n("verify");
            aa0.m("key_ops", c7254sA0);
            Optional<String> kid = getKid(protoKeySerialization.getIdRequirementOrNull());
            if (kid.isPresent()) {
                aa0.o("kid", kid.get());
            } else if (parseFrom.hasCustomKid()) {
                aa0.o("kid", parseFrom.getCustomKid().getValue());
            }
            return aa0;
        } catch (InvalidProtocolBufferException e) {
            throw new GeneralSecurityException("failed to parse value as JwtRsaSsaPkcs1PublicKey proto", e);
        }
    }

    private static AA0 convertJwtRsaSsaPss(ProtoKeySerialization protoKeySerialization) {
        String str;
        try {
            JwtRsaSsaPssPublicKey parseFrom = JwtRsaSsaPssPublicKey.parseFrom(protoKeySerialization.getValue(), ExtensionRegistryLite.getEmptyRegistry());
            int i = AnonymousClass1.$SwitchMap$com$google$crypto$tink$proto$JwtRsaSsaPssAlgorithm[parseFrom.getAlgorithm().ordinal()];
            if (i == 1) {
                str = "PS256";
            } else if (i == 2) {
                str = "PS384";
            } else {
                if (i != 3) {
                    throw new GeneralSecurityException("unknown algorithm");
                }
                str = "PS512";
            }
            AA0 aa0 = new AA0();
            aa0.o("kty", "RSA");
            aa0.o("n", Base64.urlSafeEncode(parseFrom.getN().toByteArray()));
            aa0.o("e", Base64.urlSafeEncode(parseFrom.getE().toByteArray()));
            aa0.o("use", "sig");
            aa0.o("alg", str);
            C7254sA0 c7254sA0 = new C7254sA0();
            c7254sA0.n("verify");
            aa0.m("key_ops", c7254sA0);
            Optional<String> kid = getKid(protoKeySerialization.getIdRequirementOrNull());
            if (kid.isPresent()) {
                aa0.o("kid", kid.get());
            } else if (parseFrom.hasCustomKid()) {
                aa0.o("kid", parseFrom.getCustomKid().getValue());
            }
            return aa0;
        } catch (InvalidProtocolBufferException e) {
            throw new GeneralSecurityException("failed to parse value as JwtRsaSsaPssPublicKey proto", e);
        }
    }

    private static ProtoKeySerialization convertToEcdsaKey(AA0 aa0) {
        JwtEcdsaAlgorithm jwtEcdsaAlgorithm;
        String stringItem = getStringItem(aa0, "alg");
        stringItem.getClass();
        char c = 65535;
        switch (stringItem.hashCode()) {
            case 66245349:
                if (stringItem.equals("ES256")) {
                    c = 0;
                    break;
                }
                break;
            case 66246401:
                if (stringItem.equals("ES384")) {
                    c = 1;
                    break;
                }
                break;
            case 66248104:
                if (stringItem.equals("ES512")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                expectStringItem(aa0, "crv", "P-256");
                jwtEcdsaAlgorithm = JwtEcdsaAlgorithm.ES256;
                break;
            case 1:
                expectStringItem(aa0, "crv", "P-384");
                jwtEcdsaAlgorithm = JwtEcdsaAlgorithm.ES384;
                break;
            case 2:
                expectStringItem(aa0, "crv", "P-521");
                jwtEcdsaAlgorithm = JwtEcdsaAlgorithm.ES512;
                break;
            default:
                throw new GeneralSecurityException("Unknown Ecdsa Algorithm: " + getStringItem(aa0, "alg"));
        }
        if (aa0.N.containsKey("d")) {
            throw new UnsupportedOperationException("importing ECDSA private keys is not implemented");
        }
        expectStringItem(aa0, "kty", "EC");
        validateUseIsSig(aa0);
        validateKeyOpsIsVerify(aa0);
        JwtEcdsaPublicKey.Builder y = JwtEcdsaPublicKey.newBuilder().setVersion(0).setAlgorithm(jwtEcdsaAlgorithm).setX(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(aa0, "x")))).setY(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(aa0, "y"))));
        if (aa0.N.containsKey("kid")) {
            y.setCustomKid(JwtEcdsaPublicKey.CustomKid.newBuilder().setValue(getStringItem(aa0, "kid")).build());
        }
        return ProtoKeySerialization.create(JWT_ECDSA_PUBLIC_KEY_URL, y.build().toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, OutputPrefixType.RAW, null);
    }

    private static ProtoKeySerialization convertToRsaSsaPkcs1Key(AA0 aa0) {
        JwtRsaSsaPkcs1Algorithm jwtRsaSsaPkcs1Algorithm;
        String stringItem = getStringItem(aa0, "alg");
        stringItem.getClass();
        char c = 65535;
        switch (stringItem.hashCode()) {
            case 78251122:
                if (stringItem.equals("RS256")) {
                    c = 0;
                    break;
                }
                break;
            case 78252174:
                if (stringItem.equals("RS384")) {
                    c = 1;
                    break;
                }
                break;
            case 78253877:
                if (stringItem.equals("RS512")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                jwtRsaSsaPkcs1Algorithm = JwtRsaSsaPkcs1Algorithm.RS256;
                break;
            case 1:
                jwtRsaSsaPkcs1Algorithm = JwtRsaSsaPkcs1Algorithm.RS384;
                break;
            case 2:
                jwtRsaSsaPkcs1Algorithm = JwtRsaSsaPkcs1Algorithm.RS512;
                break;
            default:
                throw new GeneralSecurityException("Unknown Rsa Algorithm: " + getStringItem(aa0, "alg"));
        }
        if (!aa0.N.containsKey("p")) {
            C4038fJ0 c4038fJ0 = aa0.N;
            if (!c4038fJ0.containsKey("q") && !c4038fJ0.containsKey("dp") && !c4038fJ0.containsKey("dq") && !c4038fJ0.containsKey("d") && !c4038fJ0.containsKey("qi")) {
                expectStringItem(aa0, "kty", "RSA");
                validateUseIsSig(aa0);
                validateKeyOpsIsVerify(aa0);
                JwtRsaSsaPkcs1PublicKey.Builder n = JwtRsaSsaPkcs1PublicKey.newBuilder().setVersion(0).setAlgorithm(jwtRsaSsaPkcs1Algorithm).setE(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(aa0, "e")))).setN(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(aa0, "n"))));
                if (c4038fJ0.containsKey("kid")) {
                    n.setCustomKid(JwtRsaSsaPkcs1PublicKey.CustomKid.newBuilder().setValue(getStringItem(aa0, "kid")).build());
                }
                return ProtoKeySerialization.create(JWT_RSA_SSA_PKCS1_PUBLIC_KEY_URL, n.build().toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, OutputPrefixType.RAW, null);
            }
        }
        throw new UnsupportedOperationException("importing RSA private keys is not implemented");
    }

    private static ProtoKeySerialization convertToRsaSsaPssKey(AA0 aa0) {
        JwtRsaSsaPssAlgorithm jwtRsaSsaPssAlgorithm;
        String stringItem = getStringItem(aa0, "alg");
        stringItem.getClass();
        char c = 65535;
        switch (stringItem.hashCode()) {
            case 76404080:
                if (stringItem.equals("PS256")) {
                    c = 0;
                    break;
                }
                break;
            case 76405132:
                if (stringItem.equals("PS384")) {
                    c = 1;
                    break;
                }
                break;
            case 76406835:
                if (stringItem.equals("PS512")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                jwtRsaSsaPssAlgorithm = JwtRsaSsaPssAlgorithm.PS256;
                break;
            case 1:
                jwtRsaSsaPssAlgorithm = JwtRsaSsaPssAlgorithm.PS384;
                break;
            case 2:
                jwtRsaSsaPssAlgorithm = JwtRsaSsaPssAlgorithm.PS512;
                break;
            default:
                throw new GeneralSecurityException("Unknown Rsa Algorithm: " + getStringItem(aa0, "alg"));
        }
        if (!aa0.N.containsKey("p")) {
            C4038fJ0 c4038fJ0 = aa0.N;
            if (!c4038fJ0.containsKey("q") && !c4038fJ0.containsKey("dq") && !c4038fJ0.containsKey("dq") && !c4038fJ0.containsKey("d") && !c4038fJ0.containsKey("qi")) {
                expectStringItem(aa0, "kty", "RSA");
                validateUseIsSig(aa0);
                validateKeyOpsIsVerify(aa0);
                JwtRsaSsaPssPublicKey.Builder n = JwtRsaSsaPssPublicKey.newBuilder().setVersion(0).setAlgorithm(jwtRsaSsaPssAlgorithm).setE(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(aa0, "e")))).setN(ByteString.copyFrom(Base64.urlSafeDecode(getStringItem(aa0, "n"))));
                if (c4038fJ0.containsKey("kid")) {
                    n.setCustomKid(JwtRsaSsaPssPublicKey.CustomKid.newBuilder().setValue(getStringItem(aa0, "kid")).build());
                }
                return ProtoKeySerialization.create(JWT_RSA_SSA_PSS_PUBLIC_KEY_URL, n.build().toByteString(), KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC, OutputPrefixType.RAW, null);
            }
        }
        throw new UnsupportedOperationException("importing RSA private keys is not implemented");
    }

    private static void expectStringItem(AA0 aa0, String str, String str2) {
        String stringItem = getStringItem(aa0, str);
        if (!stringItem.equals(str2)) {
            throw new GeneralSecurityException(AbstractC3830eU.k("unexpected ", str, " value: ", stringItem));
        }
    }

    @Deprecated
    public static String fromKeysetHandle(KeysetHandle keysetHandle, KeyAccess keyAccess) {
        return fromPublicKeysetHandle(keysetHandle);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x0058. Please report as an issue. */
    public static String fromPublicKeysetHandle(KeysetHandle keysetHandle) {
        C7254sA0 c7254sA0 = new C7254sA0();
        for (int i = 0; i < keysetHandle.size(); i++) {
            KeysetHandle.Entry at = keysetHandle.getAt(i);
            if (at.getStatus() == KeyStatus.ENABLED) {
                Key key = at.getKey();
                if (!(key instanceof LegacyProtoKey)) {
                    throw new GeneralSecurityException("only LegacyProtoKey is currently supported");
                }
                ProtoKeySerialization serialization = ((LegacyProtoKey) key).getSerialization(null);
                if (serialization.getOutputPrefixType() != OutputPrefixType.RAW && serialization.getOutputPrefixType() != OutputPrefixType.TINK) {
                    throw new GeneralSecurityException("only OutputPrefixType RAW and TINK are supported");
                }
                if (serialization.getKeyMaterialType() != KeyData.KeyMaterialType.ASYMMETRIC_PUBLIC) {
                    throw new GeneralSecurityException("only public keys can be converted");
                }
                String typeUrl = serialization.getTypeUrl();
                typeUrl.getClass();
                char c = 65535;
                switch (typeUrl.hashCode()) {
                    case -1204668709:
                        if (typeUrl.equals(JWT_ECDSA_PUBLIC_KEY_URL)) {
                            c = 0;
                            break;
                        }
                        break;
                    case 516334794:
                        if (typeUrl.equals(JWT_RSA_SSA_PKCS1_PUBLIC_KEY_URL)) {
                            c = 1;
                            break;
                        }
                        break;
                    case 1174255008:
                        if (typeUrl.equals(JWT_RSA_SSA_PSS_PUBLIC_KEY_URL)) {
                            c = 2;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        c7254sA0.m(convertJwtEcdsaKey(serialization));
                        break;
                    case 1:
                        c7254sA0.m(convertJwtRsaSsaPkcs1(serialization));
                        break;
                    case 2:
                        c7254sA0.m(convertJwtRsaSsaPss(serialization));
                        break;
                    default:
                        throw new GeneralSecurityException(AbstractC1815Rl1.g("key type ", serialization.getTypeUrl(), " is not supported"));
                }
            }
        }
        AA0 aa0 = new AA0();
        aa0.m("keys", c7254sA0);
        return aa0.toString();
    }

    private static Optional<String> getKid(@Nullable Integer num) {
        return num == null ? Optional.empty() : Optional.of(Base64.urlSafeEncode(ByteBuffer.allocate(4).putInt(num.intValue()).array()));
    }

    private static String getStringItem(AA0 aa0, String str) {
        if (!aa0.N.containsKey(str)) {
            throw new GeneralSecurityException(AbstractC5894mj.j(str, " not found"));
        }
        AbstractC8504xA0 q = aa0.q(str);
        q.getClass();
        if ((q instanceof CA0) && (aa0.q(str).i().N instanceof String)) {
            return aa0.q(str).l();
        }
        throw new GeneralSecurityException(AbstractC5894mj.j(str, " is not a string"));
    }

    @Deprecated
    public static KeysetHandle toKeysetHandle(String str, KeyAccess keyAccess) {
        return toPublicKeysetHandle(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static KeysetHandle toPublicKeysetHandle(String str) {
        ProtoKeySerialization convertToEcdsaKey;
        try {
            DA0 da0 = new DA0(new StringReader(str));
            da0.O = false;
            AA0 h = V03.b(da0).h();
            KeysetHandle.Builder newBuilder = KeysetHandle.newBuilder();
            Iterator it = h.q("keys").g().N.iterator();
            while (it.hasNext()) {
                AA0 h2 = ((AbstractC8504xA0) it.next()).h();
                String substring = getStringItem(h2, "alg").substring(0, 2);
                substring.getClass();
                char c = 65535;
                switch (substring.hashCode()) {
                    case 2222:
                        if (substring.equals("ES")) {
                            c = 0;
                        }
                        switch (c) {
                            case 0:
                                convertToEcdsaKey = convertToEcdsaKey(h2);
                                break;
                            case 1:
                                convertToEcdsaKey = convertToRsaSsaPssKey(h2);
                                break;
                            case 2:
                                convertToEcdsaKey = convertToRsaSsaPkcs1Key(h2);
                                break;
                            default:
                                throw new GeneralSecurityException("unexpected alg value: " + getStringItem(h2, "alg"));
                        }
                        newBuilder.addEntry(KeysetHandle.importKey(new LegacyProtoKey(convertToEcdsaKey, null)).withRandomId());
                    case 2563:
                        if (substring.equals("PS")) {
                            c = 1;
                        }
                        switch (c) {
                        }
                        newBuilder.addEntry(KeysetHandle.importKey(new LegacyProtoKey(convertToEcdsaKey, null)).withRandomId());
                        break;
                    case 2625:
                        if (substring.equals("RS")) {
                            c = 2;
                        }
                        switch (c) {
                        }
                        newBuilder.addEntry(KeysetHandle.importKey(new LegacyProtoKey(convertToEcdsaKey, null)).withRandomId());
                        break;
                    default:
                        switch (c) {
                        }
                        newBuilder.addEntry(KeysetHandle.importKey(new LegacyProtoKey(convertToEcdsaKey, null)).withRandomId());
                        break;
                }
            }
            if (newBuilder.size() <= 0) {
                throw new GeneralSecurityException("empty keyset");
            }
            newBuilder.getAt(0).makePrimary();
            return newBuilder.build();
        } catch (BA0 | IllegalStateException | StackOverflowError e) {
            throw new GeneralSecurityException("JWK set is invalid JSON", e);
        }
    }

    private static void validateKeyOpsIsVerify(AA0 aa0) {
        if (aa0.N.containsKey("key_ops")) {
            AbstractC8504xA0 q = aa0.q("key_ops");
            q.getClass();
            if (!(q instanceof C7254sA0)) {
                throw new GeneralSecurityException("key_ops is not an array");
            }
            C7254sA0 g = aa0.q("key_ops").g();
            if (g.N.size() != 1) {
                throw new GeneralSecurityException("key_ops must contain exactly one element");
            }
            AbstractC8504xA0 o = g.o(0);
            o.getClass();
            if (!(o instanceof CA0) || !(g.o(0).i().N instanceof String)) {
                throw new GeneralSecurityException("key_ops is not a string");
            }
            if (g.o(0).l().equals("verify")) {
                return;
            }
            throw new GeneralSecurityException("unexpected keyOps value: " + g.o(0).l());
        }
    }

    private static void validateUseIsSig(AA0 aa0) {
        if (aa0.N.containsKey("use")) {
            expectStringItem(aa0, "use", "sig");
        }
    }
}
