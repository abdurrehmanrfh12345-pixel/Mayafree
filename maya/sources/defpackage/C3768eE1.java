package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.Image;
import android.os.SystemClock;
import android.os.Trace;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: eE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3768eE1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3768eE1(InterfaceC9036zI0 interfaceC9036zI0, Context context, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, C4971j2 c4971j2, C8584xU0 c8584xU0, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(1);
        this.P = interfaceC9036zI0;
        this.Q = context;
        this.R = as;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.W = c4971j2;
        this.X = c8584xU0;
        this.V = interfaceC1367Nd14;
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean v;
        C1056Kd1 c1056Kd1;
        boolean z;
        C1056Kd1 c1056Kd12;
        boolean z2;
        switch (this.O) {
            case 0:
                Context context = (Context) obj;
                final C6264oC1 c6264oC1 = new C6264oC1(context);
                final ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                C7812uO2 c7812uO2 = (C7812uO2) C0732Ha1.c().a(C7812uO2.class);
                c7812uO2.getClass();
                final LP2 lp2 = new LP2((C7836uU2) c7812uO2.a.q(LP2.T), (Executor) c7812uO2.b.a.get(), p13.i(true != AbstractC8542xJ2.c() ? "play-services-mlkit-barcode-scanning" : "barcode-scanning"));
                final RunnableC3508dC b = EC1.b(context);
                final AS as = (AS) ((InterfaceC7329sT) this.R);
                final C8584xU0 c8584xU0 = (C8584xU0) ((InterfaceC0439Ef0) this.X);
                final InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) this.P;
                final Context context2 = (Context) this.Q;
                final InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.S;
                final InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) this.T;
                final InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.U;
                final C4971j2 c4971j2 = (C4971j2) this.W;
                final InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) this.V;
                b.a(new Runnable() { // from class: cE1
                    @Override // java.lang.Runnable
                    public final void run() {
                        EC1 ec1 = (EC1) b.get();
                        ZB1 e = new C1322Ms0(2).e();
                        e.E(c6264oC1.getSurfaceProvider());
                        C1322Ms0 c1322Ms0 = new C1322Ms0(0);
                        c1322Ms0.f();
                        C1634Ps0 c = c1322Ms0.c();
                        final LP2 lp22 = (LP2) lp2;
                        final AS as2 = (AS) as;
                        final C8584xU0 c8584xU02 = (C8584xU0) c8584xU0;
                        final Context context3 = context2;
                        final InterfaceC1367Nd1 interfaceC1367Nd15 = interfaceC1367Nd1;
                        final InterfaceC1367Nd1 interfaceC1367Nd16 = interfaceC1367Nd12;
                        final InterfaceC1367Nd1 interfaceC1367Nd17 = interfaceC1367Nd13;
                        final C4971j2 c4971j22 = c4971j2;
                        final InterfaceC1367Nd1 interfaceC1367Nd18 = interfaceC1367Nd14;
                        c.F(newSingleThreadExecutor, new InterfaceC1115Ks0() { // from class: dE1
                            /* JADX WARN: Code restructure failed: missing block: B:83:0x018e, code lost:
                            
                                if ((r13 - ((java.lang.Long) r11.get(r10)).longValue()) <= java.util.concurrent.TimeUnit.SECONDS.toMillis(30)) goto L77;
                             */
                            /* JADX WARN: Removed duplicated region for block: B:40:0x016b  */
                            /* JADX WARN: Removed duplicated region for block: B:43:0x01a1  */
                            /* JADX WARN: Removed duplicated region for block: B:54:0x0213  */
                            /* JADX WARN: Removed duplicated region for block: B:58:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:76:0x021a  */
                            /* JADX WARN: Removed duplicated region for block: B:81:0x01c1  */
                            /* JADX WARN: Removed duplicated region for block: B:82:0x0172  */
                            /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object, ol] */
                            @Override // defpackage.InterfaceC1115Ks0
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final void d(C8335wU1 c8335wU1) {
                                InterfaceC1367Nd1 interfaceC1367Nd19;
                                C4971j2 c4971j23;
                                InterfaceC1367Nd1 interfaceC1367Nd110;
                                final C6701px0 c6701px0;
                                int limit;
                                Context context4;
                                InterfaceC1367Nd1 interfaceC1367Nd111;
                                LV2 lv2;
                                QR2 qr2;
                                HashMap hashMap;
                                InterfaceC0439Ef0 interfaceC0439Ef0;
                                InterfaceC4161fo interfaceC4161fo;
                                InterfaceC7329sT interfaceC7329sT;
                                final LP2 lp23;
                                C2966b13 c2966b13;
                                Bitmap createBitmap;
                                InterfaceC4161fo interfaceC4161fo2 = lp22;
                                Context context5 = context3;
                                InterfaceC7329sT interfaceC7329sT2 = as2;
                                InterfaceC1367Nd1 interfaceC1367Nd112 = interfaceC1367Nd15;
                                InterfaceC1367Nd1 interfaceC1367Nd113 = interfaceC1367Nd16;
                                InterfaceC1367Nd1 interfaceC1367Nd114 = interfaceC1367Nd17;
                                C4971j2 c4971j24 = c4971j22;
                                InterfaceC0439Ef0 interfaceC0439Ef02 = c8584xU02;
                                InterfaceC1367Nd1 interfaceC1367Nd115 = interfaceC1367Nd18;
                                Image N = c8335wU1.O.N();
                                if (N == null) {
                                    c8335wU1.close();
                                    return;
                                }
                                int a = c8335wU1.R.a();
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                C6701px0.b(a);
                                AbstractC8082vT2.g("Only JPEG and YUV_420_888 are supported now", N.getFormat() == 256 || N.getFormat() == 35);
                                Image.Plane[] planes = N.getPlanes();
                                if (N.getFormat() == 256) {
                                    int limit2 = N.getPlanes()[0].getBuffer().limit();
                                    AbstractC8082vT2.g("Only JPEG is supported now", N.getFormat() == 256);
                                    Image.Plane[] planes2 = N.getPlanes();
                                    if (planes2 != null) {
                                        interfaceC1367Nd110 = interfaceC1367Nd115;
                                        if (planes2.length == 1) {
                                            ByteBuffer buffer = planes2[0].getBuffer();
                                            buffer.rewind();
                                            int remaining = buffer.remaining();
                                            c4971j23 = c4971j24;
                                            byte[] bArr = new byte[remaining];
                                            buffer.get(bArr);
                                            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, remaining);
                                            int width = decodeByteArray.getWidth();
                                            int height = decodeByteArray.getHeight();
                                            if (a == 0) {
                                                createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, width, height);
                                                interfaceC1367Nd19 = interfaceC1367Nd114;
                                            } else {
                                                Matrix matrix = new Matrix();
                                                interfaceC1367Nd19 = interfaceC1367Nd114;
                                                matrix.postRotate(a);
                                                createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, width, height, matrix, true);
                                            }
                                            c6701px0 = new C6701px0(createBitmap);
                                            limit = limit2;
                                        }
                                    }
                                    throw new IllegalArgumentException("Unexpected image format, JPEG should have exactly 1 image plane");
                                }
                                interfaceC1367Nd19 = interfaceC1367Nd114;
                                c4971j23 = c4971j24;
                                interfaceC1367Nd110 = interfaceC1367Nd115;
                                for (Image.Plane plane : planes) {
                                    if (plane.getBuffer() != null) {
                                        plane.getBuffer().rewind();
                                    }
                                }
                                c6701px0 = new C6701px0(N, N.getWidth(), N.getHeight(), a);
                                limit = (N.getPlanes()[0].getBuffer().limit() * 3) / 2;
                                int format = N.getFormat();
                                int height2 = N.getHeight();
                                int width2 = N.getWidth();
                                synchronized (YV2.class) {
                                    byte b2 = (byte) (((byte) 1) | 2);
                                    if (b2 != 3) {
                                        StringBuilder sb = new StringBuilder();
                                        if ((b2 & 1) == 0) {
                                            sb.append(" enableFirelog");
                                        }
                                        if ((b2 & 2) == 0) {
                                            sb.append(" firelogEventType");
                                        }
                                        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                                    }
                                    C8840yV2 c8840yV2 = new C8840yV2();
                                    synchronized (YV2.class) {
                                        try {
                                            if (YV2.a == null) {
                                                interfaceC1367Nd111 = interfaceC1367Nd112;
                                                context4 = context5;
                                                YV2.a = new WV2(0);
                                            } else {
                                                context4 = context5;
                                                interfaceC1367Nd111 = interfaceC1367Nd112;
                                            }
                                            lv2 = (LV2) YV2.a.q(c8840yV2);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                    qr2 = QR2.INPUT_IMAGE_CONSTRUCTION;
                                    lv2.getClass();
                                    long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                    hashMap = lv2.i;
                                    if (hashMap.get(qr2) != null) {
                                        interfaceC4161fo = interfaceC4161fo2;
                                        interfaceC7329sT = interfaceC7329sT2;
                                        interfaceC0439Ef0 = interfaceC0439Ef02;
                                    } else {
                                        interfaceC0439Ef0 = interfaceC0439Ef02;
                                        interfaceC4161fo = interfaceC4161fo2;
                                        interfaceC7329sT = interfaceC7329sT2;
                                    }
                                    hashMap.put(qr2, Long.valueOf(elapsedRealtime3));
                                    ?? obj2 = new Object();
                                    obj2.P = format == -1 ? format != 35 ? format != 842094169 ? format != 16 ? format != 17 ? EnumC6575pR2.UNKNOWN_FORMAT : EnumC6575pR2.NV21 : EnumC6575pR2.NV16 : EnumC6575pR2.YV12 : EnumC6575pR2.YUV_420_888 : EnumC6575pR2.BITMAP;
                                    obj2.O = CR2.ANDROID_MEDIA_IMAGE;
                                    obj2.Q = Integer.valueOf(limit & Reader.READ_DONE);
                                    obj2.S = Integer.valueOf(height2 & Reader.READ_DONE);
                                    obj2.R = Integer.valueOf(width2 & Reader.READ_DONE);
                                    obj2.N = Long.valueOf(elapsedRealtime2 & Long.MAX_VALUE);
                                    obj2.T = Integer.valueOf(Integer.MAX_VALUE & a);
                                    FR2 fr2 = new FR2(obj2);
                                    C0556Fi1 c0556Fi1 = new C0556Fi1(21, false);
                                    c0556Fi1.Q = fr2;
                                    WW ww = new WW(c0556Fi1);
                                    C2966b13 c2966b132 = lv2.e;
                                    KP2.N.execute(new PB(lv2, ww, !c2966b132.f() ? (String) c2966b132.d() : AH0.c.a(lv2.g)));
                                    lp23 = (LP2) interfaceC4161fo;
                                    synchronized (lp23) {
                                        if (lp23.N.get()) {
                                            C0836Ia1 c0836Ia1 = new C0836Ia1("This detector is already closed!", 14);
                                            c2966b13 = new C2966b13();
                                            c2966b13.g(c0836Ia1);
                                        } else if (c6701px0.c < 32 || c6701px0.d < 32) {
                                            C0836Ia1 c0836Ia12 = new C0836Ia1("InputImage width and height should be at least 32!", 3);
                                            c2966b13 = new C2966b13();
                                            c2966b13.g(c0836Ia12);
                                        } else {
                                            c2966b13 = lp23.O.a(lp23.Q, new Callable() { // from class: eI2
                                                @Override // java.util.concurrent.Callable
                                                public final Object call() {
                                                    C6841qV2 c6841qV2;
                                                    C6701px0 c6701px02 = c6701px0;
                                                    AbstractC1044Ka1 abstractC1044Ka1 = lp23;
                                                    abstractC1044Ka1.getClass();
                                                    HashMap hashMap2 = C6841qV2.S;
                                                    C3841eW2.M();
                                                    int i = AbstractC3340cW2.a;
                                                    C3841eW2.M();
                                                    if (Boolean.parseBoolean("")) {
                                                        HashMap hashMap3 = C6841qV2.S;
                                                        if (hashMap3.get("detectorTaskWithResource#run") == null) {
                                                            hashMap3.put("detectorTaskWithResource#run", new C6841qV2("detectorTaskWithResource#run"));
                                                        }
                                                        c6841qV2 = (C6841qV2) hashMap3.get("detectorTaskWithResource#run");
                                                    } else {
                                                        c6841qV2 = C6091nV2.T;
                                                    }
                                                    c6841qV2.c();
                                                    try {
                                                        List b3 = abstractC1044Ka1.O.b(c6701px02);
                                                        c6841qV2.close();
                                                        return b3;
                                                    } catch (Throwable th2) {
                                                        try {
                                                            c6841qV2.close();
                                                        } catch (Throwable th3) {
                                                            try {
                                                                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th2, th3);
                                                            } catch (Exception unused) {
                                                            }
                                                        }
                                                        throw th2;
                                                    }
                                                }
                                            }, (C9126ze2) lp23.P.O);
                                        }
                                    }
                                    C9126ze2 c9126ze2 = new C9126ze2(lp23, c6701px0.c, c6701px0.d);
                                    c2966b13.getClass();
                                    ExecutorC6411on0 executorC6411on0 = AbstractC6135ng2.a;
                                    C2966b13 c2966b133 = new C2966b13();
                                    c2966b13.b.y(new IP2(executorC6411on0, c9126ze2, c2966b133));
                                    c2966b13.l();
                                    c2966b133.b(executorC6411on0, new C3990f70(new C0858Ig(context4, (AS) interfaceC7329sT, interfaceC1367Nd111, interfaceC1367Nd113, interfaceC1367Nd19, c4971j23, (C8584xU0) interfaceC0439Ef0, interfaceC1367Nd110), 2));
                                    c2966b133.b.y(new IP2(executorC6411on0, new N2(c8335wU1, 22)));
                                    c2966b133.l();
                                    return;
                                }
                                long elapsedRealtime22 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                qr2 = QR2.INPUT_IMAGE_CONSTRUCTION;
                                lv2.getClass();
                                long elapsedRealtime32 = SystemClock.elapsedRealtime();
                                hashMap = lv2.i;
                                if (hashMap.get(qr2) != null) {
                                }
                                hashMap.put(qr2, Long.valueOf(elapsedRealtime32));
                                ?? obj22 = new Object();
                                obj22.P = format == -1 ? format != 35 ? format != 842094169 ? format != 16 ? format != 17 ? EnumC6575pR2.UNKNOWN_FORMAT : EnumC6575pR2.NV21 : EnumC6575pR2.NV16 : EnumC6575pR2.YV12 : EnumC6575pR2.YUV_420_888 : EnumC6575pR2.BITMAP;
                                obj22.O = CR2.ANDROID_MEDIA_IMAGE;
                                obj22.Q = Integer.valueOf(limit & Reader.READ_DONE);
                                obj22.S = Integer.valueOf(height2 & Reader.READ_DONE);
                                obj22.R = Integer.valueOf(width2 & Reader.READ_DONE);
                                obj22.N = Long.valueOf(elapsedRealtime22 & Long.MAX_VALUE);
                                obj22.T = Integer.valueOf(Integer.MAX_VALUE & a);
                                FR2 fr22 = new FR2(obj22);
                                C0556Fi1 c0556Fi12 = new C0556Fi1(21, false);
                                c0556Fi12.Q = fr22;
                                WW ww2 = new WW(c0556Fi12);
                                C2966b13 c2966b1322 = lv2.e;
                                KP2.N.execute(new PB(lv2, ww2, !c2966b1322.f() ? (String) c2966b1322.d() : AH0.c.a(lv2.g)));
                                lp23 = (LP2) interfaceC4161fo;
                                synchronized (lp23) {
                                }
                            }
                        });
                        ec1.e();
                        ec1.a(interfaceC9036zI0, C6204ny.c, e, c);
                    }
                }, RQ2.c(context));
                return c6264oC1;
            default:
                long longValue = ((Number) obj).longValue();
                C7025rF1 c7025rF1 = (C7025rF1) this.P;
                synchronized (c7025rF1.b) {
                    v = c7025rF1.v();
                }
                boolean z3 = true;
                if (v) {
                    C7025rF1 c7025rF12 = (C7025rF1) this.P;
                    Trace.beginSection("Recomposer:animation");
                    try {
                        c7025rF12.a.a(longValue);
                        synchronized (AbstractC2731a52.b) {
                            C1056Kd1 c1056Kd13 = ((C8144vj0) AbstractC2731a52.i.get()).h;
                            if (c1056Kd13 != null) {
                                z2 = c1056Kd13.h();
                            }
                        }
                        if (z2) {
                            AbstractC2731a52.a();
                        }
                    } finally {
                    }
                }
                C7025rF1 c7025rF13 = (C7025rF1) this.P;
                C1056Kd1 c1056Kd14 = (C1056Kd1) this.Q;
                C1056Kd1 c1056Kd15 = (C1056Kd1) this.R;
                List list = (List) this.S;
                List list2 = (List) this.T;
                c1056Kd15 = (C1056Kd1) this.U;
                list = (List) this.V;
                c1056Kd15 = (C1056Kd1) this.W;
                Set set = (Set) this.X;
                Trace.beginSection("Recomposer:recompose");
                try {
                    C7025rF1.r(c7025rF13);
                    synchronized (c7025rF13.b) {
                        try {
                            C2199Vd1 c2199Vd1 = c7025rF13.h;
                            int i = c2199Vd1.P;
                            if (i > 0) {
                                Object[] objArr = c2199Vd1.N;
                                int i2 = 0;
                                do {
                                    list.add((YO) objArr[i2]);
                                    i2++;
                                } while (i2 < i);
                            }
                            c7025rF13.h.h();
                        } finally {
                        }
                    }
                    c1056Kd14.b();
                } finally {
                }
                while (true) {
                    if (!(list.isEmpty() ^ z3) && !(list2.isEmpty() ^ z3)) {
                        try {
                            if (list.isEmpty() ^ z3) {
                                try {
                                    int size = list.size();
                                    for (int i3 = 0; i3 < size; i3++) {
                                        c1056Kd15.a((YO) list.get(i3));
                                    }
                                    int size2 = list.size();
                                    for (int i4 = 0; i4 < size2; i4++) {
                                        ((YO) list.get(i4)).f();
                                    }
                                    list.clear();
                                } catch (Exception e) {
                                    C7025rF1.C(c7025rF13, e, false, 6);
                                    C6776qF1.x(c7025rF13, list, list2, list, c1056Kd15, c1056Kd15, c1056Kd14, c1056Kd15);
                                    list.clear();
                                }
                            }
                            char c = 7;
                            try {
                                if (c1056Kd15.h()) {
                                    try {
                                        c1056Kd15.i(c1056Kd15);
                                        Object[] objArr2 = c1056Kd15.b;
                                        long[] jArr = c1056Kd15.a;
                                        int length = jArr.length - 2;
                                        if (length >= 0) {
                                            int i5 = length;
                                            int i6 = 0;
                                            while (true) {
                                                long j = jArr[i6];
                                                long[] jArr2 = jArr;
                                                if ((((~j) << c) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i7 = 8 - ((~(i6 - i5)) >>> 31);
                                                    for (int i8 = 0; i8 < i7; i8++) {
                                                        if ((j & 255) < 128) {
                                                            ((YO) objArr2[(i6 << 3) + i8]).h();
                                                        }
                                                        j >>= 8;
                                                    }
                                                    if (i7 != 8) {
                                                    }
                                                }
                                                int i9 = i5;
                                                if (i6 != i9) {
                                                    i6++;
                                                    i5 = i9;
                                                    jArr = jArr2;
                                                    c = 7;
                                                }
                                            }
                                        }
                                    } catch (Exception e2) {
                                        C7025rF1.C(c7025rF13, e2, false, 6);
                                        C6776qF1.x(c7025rF13, list, list2, list, c1056Kd15, c1056Kd15, c1056Kd14, c1056Kd15);
                                        c1056Kd15.b();
                                    }
                                }
                                if (c1056Kd15.h()) {
                                    try {
                                        try {
                                            Object[] objArr3 = c1056Kd15.b;
                                            long[] jArr3 = c1056Kd15.a;
                                            int length2 = jArr3.length - 2;
                                            if (length2 >= 0) {
                                                int i10 = 0;
                                                while (true) {
                                                    long j2 = jArr3[i10];
                                                    c1056Kd12 = c1056Kd14;
                                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i11 = 8 - ((~(i10 - length2)) >>> 31);
                                                        long j3 = j2;
                                                        for (int i12 = 0; i12 < i11; i12++) {
                                                            if ((j3 & 255) < 128) {
                                                                try {
                                                                    ((YO) objArr3[(i10 << 3) + i12]).i();
                                                                } catch (Exception e3) {
                                                                    e = e3;
                                                                    C7025rF1.C(c7025rF13, e, false, 6);
                                                                    C6776qF1.x(c7025rF13, list, list2, list, c1056Kd15, c1056Kd15, c1056Kd12, c1056Kd15);
                                                                    c1056Kd15.b();
                                                                    return C0589Fq2.a;
                                                                }
                                                            }
                                                            j3 >>= 8;
                                                        }
                                                        if (i11 != 8) {
                                                        }
                                                    }
                                                    if (i10 != length2) {
                                                        i10++;
                                                        c1056Kd14 = c1056Kd12;
                                                    }
                                                }
                                            } else {
                                                c1056Kd12 = c1056Kd14;
                                            }
                                        } catch (Exception e4) {
                                            e = e4;
                                            c1056Kd12 = c1056Kd14;
                                        }
                                    } finally {
                                    }
                                } else {
                                    c1056Kd12 = c1056Kd14;
                                }
                                synchronized (c7025rF13.b) {
                                    c7025rF13.u();
                                }
                                AbstractC2731a52.k().m();
                                c1056Kd15.b();
                                c1056Kd12.b();
                                c7025rF13.n = null;
                                return C0589Fq2.a;
                            } finally {
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    C1056Kd1 c1056Kd16 = c1056Kd14;
                    try {
                        try {
                            int size3 = list.size();
                            int i13 = 0;
                            while (i13 < size3) {
                                try {
                                    YO yo = (YO) list.get(i13);
                                    c1056Kd1 = c1056Kd16;
                                    try {
                                        YO q = C7025rF1.q(c7025rF13, yo, c1056Kd1);
                                        if (q != null) {
                                            list.add(q);
                                        }
                                        c1056Kd15.a(yo);
                                        i13++;
                                        c1056Kd16 = c1056Kd1;
                                    } catch (Exception e5) {
                                        e = e5;
                                        z = z3;
                                        C7025rF1.C(c7025rF13, e, z, 2);
                                        C6776qF1.x(c7025rF13, list, list2, list, c1056Kd15, c1056Kd15, c1056Kd1, c1056Kd15);
                                        list.clear();
                                        return C0589Fq2.a;
                                    }
                                } catch (Exception e6) {
                                    e = e6;
                                    c1056Kd1 = c1056Kd16;
                                }
                            }
                            c1056Kd14 = c1056Kd16;
                            list.clear();
                            if (c1056Kd14.h() || c7025rF13.h.m()) {
                                synchronized (c7025rF13.b) {
                                    try {
                                        List x = c7025rF13.x();
                                        int size4 = x.size();
                                        for (int i14 = 0; i14 < size4; i14++) {
                                            YO yo2 = (YO) x.get(i14);
                                            if (!c1056Kd15.c(yo2) && yo2.v(set)) {
                                                list.add(yo2);
                                            }
                                        }
                                        C2199Vd1 c2199Vd12 = c7025rF13.h;
                                        int i15 = c2199Vd12.P;
                                        int i16 = 0;
                                        for (int i17 = 0; i17 < i15; i17++) {
                                            YO yo3 = (YO) c2199Vd12.N[i17];
                                            if (!c1056Kd15.c(yo3) && !list.contains(yo3)) {
                                                list.add(yo3);
                                                i16++;
                                            } else if (i16 > 0) {
                                                Object[] objArr4 = c2199Vd12.N;
                                                objArr4[i17 - i16] = objArr4[i17];
                                            }
                                        }
                                        int i18 = i15 - i16;
                                        Arrays.fill(c2199Vd12.N, i18, i15, (Object) null);
                                        c2199Vd12.P = i18;
                                    } finally {
                                    }
                                }
                            }
                            if (list.isEmpty()) {
                                try {
                                    C6776qF1.y(list2, c7025rF13);
                                    while (!list2.isEmpty()) {
                                        List A = c7025rF13.A(list2, c1056Kd14);
                                        c1056Kd15.getClass();
                                        for (Object obj2 : A) {
                                            c1056Kd15.b[c1056Kd15.d(obj2)] = obj2;
                                        }
                                        C6776qF1.y(list2, c7025rF13);
                                    }
                                } catch (Exception e7) {
                                    C7025rF1.C(c7025rF13, e7, true, 2);
                                    C6776qF1.x(c7025rF13, list, list2, list, c1056Kd15, c1056Kd15, c1056Kd14, c1056Kd15);
                                }
                            }
                            z3 = true;
                        } finally {
                            list.clear();
                        }
                    } catch (Exception e8) {
                        e = e8;
                        c1056Kd1 = c1056Kd16;
                        z = true;
                    }
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3768eE1(C7025rF1 c7025rF1, C1056Kd1 c1056Kd1, C1056Kd1 c1056Kd12, List list, List list2, C1056Kd1 c1056Kd13, List list3, C1056Kd1 c1056Kd14, Set set) {
        super(1);
        this.P = c7025rF1;
        this.Q = c1056Kd1;
        this.R = c1056Kd12;
        this.S = list;
        this.T = list2;
        this.U = c1056Kd13;
        this.V = list3;
        this.W = c1056Kd14;
        this.X = set;
    }
}
