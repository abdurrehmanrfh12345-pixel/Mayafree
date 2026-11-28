package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.media.MediaFormat;
import android.os.Bundle;
import android.view.Surface;
import androidx.work.impl.WorkDatabase;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.gms.common.api.Status;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: pB1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6510pB1 implements InterfaceC2310Wf0, InterfaceC1360Nb2, GM1, InterfaceC7376se2, HR1 {
    public final /* synthetic */ int N;
    public Object O;
    public Object P;

    public /* synthetic */ C6510pB1(int i) {
        this.N = i;
    }

    private final void r(Throwable th) {
    }

    @Override // defpackage.InterfaceC1360Nb2
    public void a(C1256Mb2 c1256Mb2) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.P;
        linkedHashMap.clear();
        Iterator it = c1256Mb2.N.iterator();
        while (it.hasNext()) {
            Object b = ((C3771eF0) this.O).b(it.next());
            Integer num = (Integer) linkedHashMap.get(b);
            int intValue = num != null ? num.intValue() : 0;
            if (intValue == 7) {
                it.remove();
            } else {
                linkedHashMap.put(b, Integer.valueOf(intValue + 1));
            }
        }
    }

    @Override // defpackage.GM1
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        C7230s40 c7230s40 = IM1.R;
        IM1 im1 = (IM1) this.O;
        im1.getClass();
        ArrayList arrayList = new ArrayList();
        C2125Ul c2125Ul = (C2125Ul) this.P;
        Long d = IM1.d(sQLiteDatabase, c2125Ul);
        if (d != null) {
            IM1.y(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{d.toString()}, null, null, null, String.valueOf(im1.Q.b)), new C0556Fi1(im1, arrayList, c2125Ul, 4));
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append(((C8901yl) arrayList.get(i)).a);
            if (i < arrayList.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        IM1.y(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new C2258Vs0(hashMap, 17));
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            C8901yl c8901yl = (C8901yl) listIterator.next();
            if (hashMap.containsKey(Long.valueOf(c8901yl.a))) {
                C4911in1 c = c8901yl.c.c();
                long j = c8901yl.a;
                for (HM1 hm1 : (Set) hashMap.get(Long.valueOf(j))) {
                    c.c(hm1.a, hm1.b);
                }
                listIterator.set(new C8901yl(j, c8901yl.b, c.f()));
            }
        }
        return arrayList;
    }

    @Override // defpackage.HR1
    public int b(int i) {
        do {
            C7866uc0 c7866uc0 = (C7866uc0) this.P;
            c7866uc0.b(i);
            i = ((BreakIterator) c7866uc0.e).preceding(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.O).charAt(i)));
        return i;
    }

    @Override // defpackage.InterfaceC7376se2
    public Object c() {
        IM1 im1 = (IM1) ((C4431gs2) this.O).c;
        im1.getClass();
        return (Iterable) im1.g(new C6510pB1(15, im1, (C2125Ul) this.P));
    }

    @Override // defpackage.HR1
    public int d(int i) {
        do {
            C7866uc0 c7866uc0 = (C7866uc0) this.P;
            c7866uc0.b(i);
            i = ((BreakIterator) c7866uc0.e).following(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.O).charAt(i - 1)));
        return i;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x00ca. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:63:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010e A[Catch: all -> 0x00dd, TryCatch #1 {all -> 0x00dd, blocks: (B:31:0x00c4, B:32:0x00ca, B:36:0x0131, B:50:0x00cf, B:53:0x00d5, B:54:0x00dc, B:56:0x00e3, B:58:0x00f1, B:59:0x0104, B:61:0x0108, B:64:0x010e, B:66:0x0112, B:67:0x011c, B:69:0x0129), top: B:30:0x00c4 }] */
    @Override // defpackage.InterfaceC2310Wf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void e(Object obj) {
        CameraDevice cameraDevice;
        boolean z;
        C0358Dl c0358Dl;
        boolean z2;
        C0358Dl c0358Dl2 = null;
        switch (this.N) {
            case 2:
                C5701lx0 c5701lx0 = (C5701lx0) obj;
                C4392gj c4392gj = (C4392gj) this.P;
                if (!c4392gj.i || c4392gj.l != ((C4480h40) this.O)) {
                    c5701lx0.a();
                    return;
                }
                boolean z3 = c4392gj.o;
                InterfaceC5143jj interfaceC5143jj = c4392gj.e;
                InterfaceC5143jj interfaceC5143jj2 = c4392gj.d;
                if (z3) {
                    AbstractC9082zT2.h(null, c4392gj.p > 0);
                    if (System.nanoTime() - c4392gj.p >= c4392gj.f) {
                        AbstractC9082zT2.h(null, c4392gj.o);
                        try {
                            interfaceC5143jj2.d();
                            interfaceC5143jj.f();
                            c4392gj.o = false;
                        } catch (C4893ij unused) {
                            c4392gj.p = System.nanoTime();
                        }
                    }
                }
                if (!c4392gj.o) {
                    interfaceC5143jj = interfaceC5143jj2;
                }
                if (c5701lx0.f.get()) {
                    throw new IllegalStateException("The buffer is submitted or canceled.");
                }
                ByteBuffer byteBuffer = c5701lx0.c;
                C1601Pk read = interfaceC5143jj.read(byteBuffer);
                int i = read.a;
                if (i > 0) {
                    if (c4392gj.r) {
                        byte[] bArr = c4392gj.s;
                        if (bArr == null || bArr.length < i) {
                            c4392gj.s = new byte[i];
                        }
                        int position = byteBuffer.position();
                        byteBuffer.put(c4392gj.s, 0, i);
                        byteBuffer.limit(byteBuffer.position()).position(position);
                    }
                    Executor executor = c4392gj.j;
                    long j = read.b;
                    if (executor != null && j - c4392gj.u >= 200) {
                        c4392gj.u = j;
                        C6527pF2 c6527pF2 = c4392gj.k;
                        if (c4392gj.v == 2) {
                            ShortBuffer asShortBuffer = byteBuffer.asShortBuffer();
                            double d = 0.0d;
                            while (asShortBuffer.hasRemaining()) {
                                d = Math.max(d, Math.abs((int) asShortBuffer.get()));
                            }
                            c4392gj.t = d / 32767.0d;
                            if (c6527pF2 != null) {
                                executor.execute(new D7(7, c4392gj, c6527pF2));
                            }
                        }
                    }
                    byteBuffer.limit(byteBuffer.position() + i);
                    long micros = TimeUnit.NANOSECONDS.toMicros(j);
                    if (c5701lx0.f.get()) {
                        throw new IllegalStateException("The buffer is submitted or canceled.");
                    }
                    AbstractC9082zT2.e(micros >= 0);
                    c5701lx0.g = micros;
                    c5701lx0.b();
                } else {
                    c5701lx0.a();
                }
                c4392gj.c();
                return;
            case 3:
                ((C8945yw) this.P).Y.remove((C7707tz) this.O);
                int C = AbstractC8195vw.C(((C8945yw) this.P).m0);
                if (C != 5) {
                    if (C != 6) {
                        if (C != 7) {
                            return;
                        }
                    } else if (((C8945yw) this.P).W == 0) {
                        return;
                    }
                }
                if (!((C8945yw) this.P).v() || (cameraDevice = ((C8945yw) this.P).V) == null) {
                    return;
                }
                AbstractC4623he.a(cameraDevice);
                ((C8945yw) this.P).V = null;
                return;
            case TYPE_ENUM_VALUE:
                V30 v30 = (V30) obj;
                Objects.toString(v30);
                if (v30 == null) {
                    return;
                }
                AbstractC9082zT2.h(null, ((EF1) this.P).V == ((C1017Jt2) this.O));
                AbstractC9082zT2.h(null, ((EF1) this.P).B == null);
                EF1 ef1 = (EF1) this.P;
                C1017Jt2 c1017Jt2 = (C1017Jt2) this.O;
                ef1.getClass();
                C5731m40 c5731m40 = (C5731m40) c1017Jt2.S;
                ef1.B = c5731m40;
                ((InterfaceC0917Iu2) c5731m40.g).b();
                MediaFormat mediaFormat = ef1.B.d;
                if (mediaFormat.containsKey("bitrate")) {
                    mediaFormat.getInteger("bitrate");
                }
                int i2 = 4;
                Surface surface = c1017Jt2.O != 4 ? null : (Surface) c1017Jt2.T;
                ef1.x = surface;
                ef1.y(surface);
                ExecutorC3081bU1 executorC3081bU1 = ef1.c;
                C7525tF1 c7525tF1 = new C7525tF1(ef1);
                c1017Jt2.V = executorC3081bU1;
                c1017Jt2.W = c7525tF1;
                OJ2.a(OJ2.g((InterfaceFutureC8790yJ0) c1017Jt2.Z), new C4275gF2(ef1, c1017Jt2), executorC3081bU1);
                EF1 ef12 = (EF1) this.P;
                synchronized (ef12.f) {
                    try {
                        switch (ef12.h.ordinal()) {
                            case 0:
                                ef12.z(DF1.Q);
                                z = false;
                                i2 = 0;
                                c0358Dl = null;
                                break;
                            case 1:
                                z = false;
                                if (ef12.k == null) {
                                    i2 = 0;
                                    c0358Dl = null;
                                    break;
                                } else if (ef12.a0 == 3) {
                                    c0358Dl = ef12.l;
                                    ef12.l = null;
                                    ef12.w();
                                    Set set = EF1.b0;
                                } else {
                                    i2 = 0;
                                    c0358Dl2 = ef12.p(ef12.h);
                                    c0358Dl = null;
                                }
                            case 2:
                                z = true;
                                if (ef12.k == null) {
                                }
                                break;
                            case 3:
                            case 7:
                                throw new AssertionError("Incorrectly invoke onConfigured() in state " + ef12.h);
                            case 4:
                                z2 = false;
                                AbstractC9082zT2.h("Unexpectedly invoke onConfigured() when there's a non-persistent in-progress recording", ef12.n());
                                z = z2;
                                i2 = 0;
                                r3 = true;
                                c0358Dl = null;
                                break;
                            case 5:
                                z2 = true;
                                AbstractC9082zT2.h("Unexpectedly invoke onConfigured() when there's a non-persistent in-progress recording", ef12.n());
                                z = z2;
                                i2 = 0;
                                r3 = true;
                                c0358Dl = null;
                                break;
                            case 6:
                                if (!ef12.g) {
                                    throw new AssertionError("Unexpectedly invoke onConfigured() in a STOPPING state when it's not waiting for a new surface.");
                                }
                                z = false;
                                i2 = 0;
                                c0358Dl = null;
                                break;
                            default:
                                z = false;
                                i2 = 0;
                                c0358Dl = null;
                                break;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (r3) {
                    ef12.E(ef12.n, true);
                    ef12.B.k();
                    if (z) {
                        ef12.B.e();
                        return;
                    }
                    return;
                }
                if (c0358Dl2 != null) {
                    ef12.C(c0358Dl2, z);
                    return;
                } else {
                    if (c0358Dl != null) {
                        ef12.i(c0358Dl, i2);
                        return;
                    }
                    return;
                }
            case 16:
                AbstractC9082zT2.h(null, ((C2165Uv) this.O).b(null));
                return;
            default:
                AbstractC9082zT2.h("Unexpected result from SurfaceRequest. Surface was provided twice.", ((C1709Ql) obj).a != 3);
                ((SurfaceTexture) this.O).release();
                C9154zl2 c9154zl2 = ((TextureViewSurfaceTextureListenerC8904yl2) this.P).N;
                if (c9154zl2.j != null) {
                    c9154zl2.j = null;
                    return;
                }
                return;
        }
    }

    @Override // defpackage.HR1
    public int f(int i) {
        CharSequence charSequence;
        do {
            C7866uc0 c7866uc0 = (C7866uc0) this.P;
            c7866uc0.b(i);
            i = ((BreakIterator) c7866uc0.e).following(i);
            if (i != -1) {
                charSequence = (CharSequence) this.O;
                if (i == charSequence.length()) {
                }
            }
            return -1;
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    @Override // defpackage.InterfaceC1360Nb2
    public boolean g(Object obj, Object obj2) {
        C3771eF0 c3771eF0 = (C3771eF0) this.O;
        return TX2.b(c3771eF0.b(obj), c3771eF0.b(obj2));
    }

    @Override // defpackage.HR1
    public int h(int i) {
        do {
            C7866uc0 c7866uc0 = (C7866uc0) this.P;
            c7866uc0.b(i);
            i = ((BreakIterator) c7866uc0.e).preceding(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.O).charAt(i - 1)));
        return i;
    }

    public C0669Gk2 i(List list) {
        InterfaceC8222w20 interfaceC8222w20;
        Exception e;
        InterfaceC8222w20 interfaceC8222w202;
        try {
            int size = list.size();
            int i = 0;
            interfaceC8222w20 = null;
            while (i < size) {
                try {
                    interfaceC8222w202 = (InterfaceC8222w20) list.get(i);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    interfaceC8222w202.a((C20) this.P);
                    i++;
                    interfaceC8222w20 = interfaceC8222w202;
                } catch (Exception e3) {
                    e = e3;
                    interfaceC8222w20 = interfaceC8222w202;
                    StringBuilder sb = new StringBuilder();
                    StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                    sb2.append(((C7866uc0) ((C20) this.P).f).e());
                    sb2.append(", composition=");
                    sb2.append(((C20) this.P).c());
                    sb2.append(", selection=");
                    C20 c20 = (C20) this.P;
                    sb2.append((Object) C4904il2.g(JO2.a(c20.b, c20.c)));
                    sb2.append("):");
                    sb.append(sb2.toString());
                    sb.append('\n');
                    SK.Q(list, sb, "\n", new C1(26, interfaceC8222w20, this), 60);
                    throw new RuntimeException(sb.toString(), e);
                }
            }
            C20 c202 = (C20) this.P;
            c202.getClass();
            C9119zd c9119zd = new C9119zd(6, ((C7866uc0) c202.f).toString(), null);
            C20 c203 = (C20) this.P;
            long a = JO2.a(c203.b, c203.c);
            C4904il2 c4904il2 = C4904il2.f(((C0669Gk2) this.O).b) ? null : new C4904il2(a);
            C0669Gk2 c0669Gk2 = new C0669Gk2(c9119zd, c4904il2 != null ? c4904il2.a : JO2.a(C4904il2.d(a), C4904il2.e(a)), ((C20) this.P).c());
            this.O = c0669Gk2;
            return c0669Gk2;
        } catch (Exception e4) {
            interfaceC8222w20 = null;
            e = e4;
        }
    }

    public C4106fa0 j() {
        return new C4106fa0((String) this.O, ((HashMap) this.P) == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap((HashMap) this.P)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CctBackendFactory k(String str) {
        Bundle bundle;
        Map map;
        PackageManager packageManager;
        ServiceInfo serviceInfo;
        if (((Map) this.P) == null) {
            Context context = (Context) this.O;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128)) != null) {
                bundle = serviceInfo.metaData;
                if (bundle != null) {
                    map = Collections.emptyMap();
                } else {
                    HashMap hashMap = new HashMap();
                    for (String str2 : bundle.keySet()) {
                        Object obj = bundle.get(str2);
                        if ((obj instanceof String) && str2.startsWith("backend:")) {
                            for (String str3 : ((String) obj).split(",", -1)) {
                                String trim = str3.trim();
                                if (!trim.isEmpty()) {
                                    hashMap.put(trim, str2.substring(8));
                                }
                            }
                        }
                    }
                    map = hashMap;
                }
                this.P = map;
            }
            bundle = null;
            if (bundle != null) {
            }
            this.P = map;
        }
        String str4 = (String) ((Map) this.P).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException unused2) {
            StringBuilder sb = new StringBuilder("Class ");
            sb.append(str4);
            sb.append(" is not found.");
            return null;
        } catch (IllegalAccessException unused3) {
            StringBuilder sb2 = new StringBuilder("Could not instantiate ");
            sb2.append(str4);
            sb2.append(".");
            return null;
        } catch (InstantiationException unused4) {
            StringBuilder sb3 = new StringBuilder("Could not instantiate ");
            sb3.append(str4);
            sb3.append(".");
            return null;
        } catch (NoSuchMethodException unused5) {
            "Could not instantiate ".concat(str4);
            return null;
        } catch (InvocationTargetException unused6) {
            "Could not instantiate ".concat(str4);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [zy0, xy0] */
    public int l() {
        Integer num = (Integer) this.O;
        if (num == null) {
            return 1;
        }
        if (num.intValue() == 401) {
            return 2;
        }
        if (num.intValue() == 403) {
            return 3;
        }
        if (num.intValue() == 404 || num.intValue() == 410) {
            return 4;
        }
        if (num.intValue() == 429) {
            return 5;
        }
        if (num.intValue() == 400 || num.intValue() == 422) {
            return 6;
        }
        return new C8704xy0(500, 599, 1).e(num.intValue()) ? 7 : 8;
    }

    public Long m(String str) {
        C2798aM1 g = C2798aM1.g(1, "SELECT long_value FROM Preference where `key`=?");
        g.q(1, str);
        WorkDatabase workDatabase = (WorkDatabase) this.O;
        workDatabase.b();
        Long l = null;
        Cursor n = workDatabase.n(g, null);
        try {
            if (n.moveToFirst() && !n.isNull(0)) {
                l = Long.valueOf(n.getLong(0));
            }
            return l;
        } finally {
            n.close();
            g.m();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [zy0, xy0] */
    public boolean n() {
        Integer num = (Integer) this.O;
        return num != null && new C8704xy0(200, 299, 1).e(num.intValue());
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x003e. Please report as an issue. */
    @Override // defpackage.InterfaceC2310Wf0
    public void o(Throwable th) {
        C0358Dl c0358Dl;
        switch (this.N) {
            case 2:
                C4392gj c4392gj = (C4392gj) this.P;
                if (c4392gj.l == ((C4480h40) this.O) && !(th instanceof IllegalStateException)) {
                    Executor executor = c4392gj.j;
                    C6527pF2 c6527pF2 = c4392gj.k;
                    if (executor == null || c6527pF2 == null) {
                        return;
                    }
                    executor.execute(new D7(4, c6527pF2, th));
                    return;
                }
                return;
            case 3:
                return;
            case TYPE_ENUM_VALUE:
                Objects.toString(th);
                EF1 ef1 = (EF1) this.P;
                synchronized (ef1.f) {
                    try {
                        c0358Dl = null;
                        switch (ef1.h.ordinal()) {
                            case 1:
                            case 2:
                                C0358Dl c0358Dl2 = ef1.l;
                                ef1.l = null;
                                c0358Dl = c0358Dl2;
                            case 0:
                                if (ef1.j != -1) {
                                    ef1.j = -1;
                                    ef1.a.e(new C0982Jl(-1, EF1.l(ef1.h), ef1.p));
                                }
                                ef1.z(DF1.V);
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                                throw new AssertionError("Encountered encoder setup error while in unexpected state " + ef1.h + ": " + th);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (c0358Dl != null) {
                    ef1.i(c0358Dl, 7);
                    return;
                }
                return;
            case 16:
                if (th instanceof C4873id2) {
                    AbstractC9082zT2.h(null, ((InterfaceFutureC8790yJ0) this.P).cancel(false));
                    return;
                } else {
                    AbstractC9082zT2.h(null, ((C2165Uv) this.O).b(null));
                    return;
                }
            default:
                throw new IllegalStateException("SurfaceReleaseFuture did not complete nicely.", th);
        }
    }

    public SharedPreferences p() {
        return (SharedPreferences) ((C0021Ae2) this.P).getValue();
    }

    public void q(C6260oB1 c6260oB1) {
        WorkDatabase workDatabase = (WorkDatabase) this.O;
        workDatabase.b();
        workDatabase.c();
        try {
            ((VW) this.P).g(c6260oB1);
            workDatabase.p();
        } finally {
            workDatabase.k();
        }
    }

    public void s(C0669Gk2 c0669Gk2, C1708Qk2 c1708Qk2) {
        C4904il2 c = ((C20) this.P).c();
        C4904il2 c4904il2 = c0669Gk2.c;
        boolean z = true;
        boolean z2 = !TX2.b(c4904il2, c);
        C9119zd c9119zd = ((C0669Gk2) this.O).a;
        C9119zd c9119zd2 = c0669Gk2.a;
        boolean b = TX2.b(c9119zd, c9119zd2);
        boolean z3 = false;
        long j = c0669Gk2.b;
        if (!b) {
            this.P = new C20(c9119zd2, j);
        } else if (C4904il2.a(((C0669Gk2) this.O).b, j)) {
            z = false;
        } else {
            ((C20) this.P).f(C4904il2.e(j), C4904il2.d(j));
            z3 = true;
            z = false;
        }
        if (c4904il2 == null) {
            C20 c20 = (C20) this.P;
            c20.d = -1;
            c20.e = -1;
        } else {
            long j2 = c4904il2.a;
            if (!C4904il2.b(j2)) {
                ((C20) this.P).e(C4904il2.e(j2), C4904il2.d(j2));
            }
        }
        if (z || (!z3 && z2)) {
            C20 c202 = (C20) this.P;
            c202.d = -1;
            c202.e = -1;
            c0669Gk2 = C0669Gk2.a(c0669Gk2, null, 0L, 3);
        }
        C0669Gk2 c0669Gk22 = (C0669Gk2) this.O;
        this.O = c0669Gk2;
        if (c1708Qk2 != null) {
            c1708Qk2.a(c0669Gk22, c0669Gk2);
        }
    }

    public void t(C0129Bf2 c0129Bf2) {
        p().edit().putLong("last_line_ms", c0129Bf2.a).putLong("conversation_start_ms", c0129Bf2.b).putLong("gap_before_ms", c0129Bf2.c).putLong("usual_ms", c0129Bf2.d).putInt("conversations", c0129Bf2.e).apply();
    }

    public void u(C5559lN2 c5559lN2) {
        if (((HashMap) this.P) == null) {
            this.P = new HashMap();
        }
        ((HashMap) this.P).put(InterfaceC8808yN2.class, c5559lN2);
    }

    public void v(boolean z, Status status) {
        HashMap hashMap;
        HashMap hashMap2;
        synchronized (((Map) this.O)) {
            hashMap = new HashMap((Map) this.O);
        }
        synchronized (((Map) this.P)) {
            hashMap2 = new HashMap((Map) this.P);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                AbstractC8232w42.l(entry.getKey());
                throw null;
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C5885mg2) entry2.getKey()).a(new C5874me(status));
            }
        }
    }

    public /* synthetic */ C6510pB1(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    public /* synthetic */ C6510pB1(Object obj, int i) {
        this.N = i;
        this.P = null;
        this.O = obj;
    }

    public /* synthetic */ C6510pB1(Object obj, Object obj2, boolean z, int i) {
        this.N = i;
        this.P = obj;
        this.O = obj2;
    }

    public C6510pB1() {
        this.N = 20;
        this.O = Collections.synchronizedMap(new WeakHashMap());
        this.P = Collections.synchronizedMap(new WeakHashMap());
    }

    public C6510pB1(Context context, int i) {
        this.N = i;
        switch (i) {
            case 21:
                this.P = new AtomicLong(-1L);
                this.O = new AbstractC0039Aj0(context, UH2.i, new C0237Cg2("mlkit:vision"), C9144zj0.b);
                return;
            default:
                this.O = context;
                this.P = new C0021Ae2(new C8461x(this, 26));
                return;
        }
    }

    public C6510pB1(WorkDatabase workDatabase) {
        this.N = 0;
        this.O = workDatabase;
        this.P = new VW(workDatabase, 1);
    }

    public C6510pB1(C3771eF0 c3771eF0) {
        this.N = 10;
        this.O = c3771eF0;
        this.P = new LinkedHashMap();
    }
}
