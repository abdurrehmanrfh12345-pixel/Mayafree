package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class TI2 {
    public final Map a;
    public final Map b;
    public final InterfaceC2527Yh1 c;

    public /* synthetic */ TI2(HashMap hashMap, HashMap hashMap2, InterfaceC2527Yh1 interfaceC2527Yh1) {
        this.a = hashMap;
        this.b = hashMap2;
        this.c = interfaceC2527Yh1;
    }

    public byte[] a(VR2 vr2) {
        KI2 ki2;
        InterfaceC2527Yh1 interfaceC2527Yh1;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Map map = this.a;
            ki2 = new KI2(byteArrayOutputStream, map, this.b, this.c);
            interfaceC2527Yh1 = (InterfaceC2527Yh1) map.get(VR2.class);
        } catch (IOException unused) {
        }
        if (interfaceC2527Yh1 == null) {
            throw new RuntimeException("No encoder for ".concat(String.valueOf(VR2.class)));
        }
        interfaceC2527Yh1.a(vr2, ki2);
        return byteArrayOutputStream.toByteArray();
    }

    public byte[] b(DY2 dy2) {
        CN2 cn2;
        InterfaceC2527Yh1 interfaceC2527Yh1;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Map map = this.a;
            cn2 = new CN2(byteArrayOutputStream, map, this.b, this.c);
            interfaceC2527Yh1 = (InterfaceC2527Yh1) map.get(DY2.class);
        } catch (IOException unused) {
        }
        if (interfaceC2527Yh1 == null) {
            throw new RuntimeException("No encoder for ".concat(String.valueOf(DY2.class)));
        }
        interfaceC2527Yh1.a(dy2, cn2);
        return byteArrayOutputStream.toByteArray();
    }
}
