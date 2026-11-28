package defpackage;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: ry, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7203ry {
    public final StringBuilder a = new StringBuilder();
    public final Object b;
    public int c;
    public final C8861yb d;
    public final HashMap e;
    public int f;

    public C7203ry(C8861yb c8861yb) {
        Object obj = new Object();
        this.b = obj;
        this.e = new HashMap();
        this.c = 1;
        synchronized (obj) {
            this.d = c8861yb;
            this.f = this.c;
        }
    }

    public final C6704py a(String str) {
        HashMap hashMap = this.e;
        for (InterfaceC2689Zw interfaceC2689Zw : hashMap.keySet()) {
            if (str.equals(interfaceC2689Zw.a().e())) {
                return (C6704py) hashMap.get(interfaceC2689Zw);
            }
        }
        return null;
    }

    public final void b() {
        boolean a = YZ2.a(3, "CameraStateRegistry");
        StringBuilder sb = this.a;
        if (a) {
            sb.setLength(0);
            sb.append("Recalculating open cameras:\n");
            sb.append(String.format(Locale.US, "%-45s%-22s\n", "Camera", "State"));
            sb.append("-------------------------------------------------------------------\n");
        }
        int i = 0;
        for (Map.Entry entry : this.e.entrySet()) {
            if (YZ2.a(3, "CameraStateRegistry")) {
                sb.append(String.format(Locale.US, "%-45s%-22s\n", ((InterfaceC2689Zw) entry.getKey()).toString(), ((C6704py) entry.getValue()).a != null ? ((C6704py) entry.getValue()).a.toString() : "UNKNOWN"));
            }
            EnumC0926Ix enumC0926Ix = ((C6704py) entry.getValue()).a;
            if (enumC0926Ix != null && enumC0926Ix.N) {
                i++;
            }
        }
        if (YZ2.a(3, "CameraStateRegistry")) {
            sb.append("-------------------------------------------------------------------\n");
            Locale locale = Locale.US;
            sb.append(AbstractC6454oy.e(i, this.c, "Open count: ", " (Max allowed: ", ")"));
        }
        this.f = Math.max(this.c - i, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d A[Catch: all -> 0x004b, TryCatch #0 {all -> 0x004b, blocks: (B:4:0x0005, B:6:0x001d, B:8:0x0032, B:11:0x0039, B:13:0x004d, B:15:0x0051, B:17:0x0055, B:23:0x0065, B:25:0x006d, B:28:0x0078, B:31:0x0086, B:32:0x0089, B:37:0x0061), top: B:3:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0086 A[Catch: all -> 0x004b, TryCatch #0 {all -> 0x004b, blocks: (B:4:0x0005, B:6:0x001d, B:8:0x0032, B:11:0x0039, B:13:0x004d, B:15:0x0051, B:17:0x0055, B:23:0x0065, B:25:0x006d, B:28:0x0078, B:31:0x0086, B:32:0x0089, B:37:0x0061), top: B:3:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(InterfaceC2689Zw interfaceC2689Zw) {
        boolean z;
        synchronized (this.b) {
            try {
                C6704py c6704py = (C6704py) this.e.get(interfaceC2689Zw);
                AbstractC9082zT2.g(c6704py, "Camera must first be registered with registerCamera()");
                z = true;
                if (YZ2.a(3, "CameraStateRegistry")) {
                    this.a.setLength(0);
                    StringBuilder sb = this.a;
                    Locale locale = Locale.US;
                    Integer valueOf = Integer.valueOf(this.f);
                    EnumC0926Ix enumC0926Ix = c6704py.a;
                    sb.append(String.format(locale, "tryOpenCamera(%s) [Available Cameras: %d, Already Open: %b (Previous state: %s)]", interfaceC2689Zw, valueOf, Boolean.valueOf(enumC0926Ix != null && enumC0926Ix.N), c6704py.a));
                }
                if (this.f <= 0) {
                    EnumC0926Ix enumC0926Ix2 = c6704py.a;
                    if (!(enumC0926Ix2 != null && enumC0926Ix2.N)) {
                        z = false;
                        if (YZ2.a(3, "CameraStateRegistry")) {
                            StringBuilder sb2 = this.a;
                            Locale locale2 = Locale.US;
                            sb2.append(" --> ".concat(z ? "SUCCESS" : "FAIL"));
                            this.a.getClass();
                        }
                        if (z) {
                            b();
                        }
                    }
                }
                c6704py.a = EnumC0926Ix.OPENING;
                if (YZ2.a(3, "CameraStateRegistry")) {
                }
                if (z) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0055 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(String str, String str2) {
        boolean z;
        boolean z2;
        synchronized (this.b) {
            try {
                boolean z3 = true;
                if (this.d.N != 2) {
                    return true;
                }
                EnumC0926Ix enumC0926Ix = null;
                EnumC0926Ix enumC0926Ix2 = a(str) != null ? a(str).a : null;
                if (str2 != null && a(str2) != null) {
                    enumC0926Ix = a(str2).a;
                }
                EnumC0926Ix enumC0926Ix3 = EnumC0926Ix.OPEN;
                if (!enumC0926Ix3.equals(enumC0926Ix2) && !EnumC0926Ix.CONFIGURED.equals(enumC0926Ix2)) {
                    z = false;
                    if (!enumC0926Ix3.equals(enumC0926Ix) && !EnumC0926Ix.CONFIGURED.equals(enumC0926Ix)) {
                        z2 = false;
                        if (z || !z2) {
                            z3 = false;
                        }
                        return z3;
                    }
                    z2 = true;
                    if (z) {
                    }
                    z3 = false;
                    return z3;
                }
                z = true;
                if (!enumC0926Ix3.equals(enumC0926Ix)) {
                    z2 = false;
                    if (z) {
                    }
                    z3 = false;
                    return z3;
                }
                z2 = true;
                if (z) {
                }
                z3 = false;
                return z3;
            } finally {
            }
        }
    }
}
