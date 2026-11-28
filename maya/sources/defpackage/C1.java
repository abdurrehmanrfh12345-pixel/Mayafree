package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Build;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputConnection;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class C1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1(int i, Object obj, Object obj2) {
        super(1);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        FJ0 fj0;
        InputConnection inputConnection;
        String concat;
        Object rk1;
        Bitmap createBitmap;
        Object value;
        Object value2;
        Object value3;
        C8707xz c8707xz;
        ArrayList arrayList;
        Object rk12;
        Bitmap createBitmap2;
        int i = 6;
        int i2 = 4;
        boolean z = true;
        char c = 1;
        switch (this.O) {
            case 0:
                if (((EnumC5787mI0) obj) == EnumC5787mI0.ON_RESUME) {
                    HJ0 hj0 = (HJ0) this.P;
                    hj0.getClass();
                    AccessibilityManager accessibilityManager = (AccessibilityManager) this.Q;
                    hj0.N.setValue(Boolean.valueOf(accessibilityManager.isEnabled()));
                    accessibilityManager.addAccessibilityStateChangeListener(hj0);
                    GJ0 gj0 = hj0.O;
                    if (gj0 != null) {
                        gj0.a.setValue(Boolean.valueOf(accessibilityManager.isTouchExplorationEnabled()));
                        accessibilityManager.addTouchExplorationStateChangeListener(gj0);
                    }
                    if (Build.VERSION.SDK_INT >= 33 && (fj0 = hj0.P) != null) {
                        fj0.a.setValue(Boolean.valueOf(HJ0.c(accessibilityManager)));
                        EJ0.a(accessibilityManager, AbstractC2582Yv0.e(fj0));
                    }
                }
                return C0589Fq2.a;
            case 1:
                KX2.d((InterfaceC7329sT) this.P, null, 0, new C6230o4(null, (Context) this.Q, ((Boolean) obj).booleanValue()), 3);
                return C0589Fq2.a;
            case 2:
                return ((C8741y7) this.P).k0(((C8237w6) this.Q).c, (String) obj);
            case 3:
                ((InterfaceC1974Sz0) this.P).g(null);
                ((C5004jA0) ((ML) this.Q)).g(null);
                return C0589Fq2.a;
            case 4:
                Context context = (Context) this.P;
                Context applicationContext = context.getApplicationContext();
                ComponentCallbacks2C0106Ba componentCallbacks2C0106Ba = (ComponentCallbacks2C0106Ba) this.Q;
                applicationContext.registerComponentCallbacks(componentCallbacks2C0106Ba);
                return new C0002Aa(0, context, componentCallbacks2C0106Ba);
            case 5:
                Context context2 = (Context) this.P;
                Context applicationContext2 = context2.getApplicationContext();
                ComponentCallbacks2C0210Ca componentCallbacks2C0210Ca = (ComponentCallbacks2C0210Ca) this.Q;
                applicationContext2.registerComponentCallbacks(componentCallbacks2C0210Ca);
                return new C0002Aa(z ? 1 : 0, context2, componentCallbacks2C0210Ca);
            case 6:
                return new C7950ux0((C7282sH0) this.P, new C8461x((C1253Mb) this.Q, i2));
            case 7:
                C7950ux0 c7950ux0 = (C7950ux0) this.P;
                synchronized (c7950ux0.c) {
                    try {
                        c7950ux0.e = true;
                        C2199Vd1 c2199Vd1 = c7950ux0.d;
                        int i3 = c2199Vd1.P;
                        if (i3 > 0) {
                            Object[] objArr = c2199Vd1.N;
                            int i4 = 0;
                            do {
                                InputConnectionC1487Oh1 inputConnectionC1487Oh1 = (InputConnectionC1487Oh1) ((WeakReference) objArr[i4]).get();
                                if (inputConnectionC1487Oh1 != null && (inputConnection = inputConnectionC1487Oh1.b) != null) {
                                    inputConnectionC1487Oh1.a(inputConnection);
                                    inputConnectionC1487Oh1.b = null;
                                }
                                i4++;
                            } while (i4 < i3);
                        }
                        c7950ux0.d.h();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((C1253Mb) this.Q).O.a.f();
                return C0589Fq2.a;
            case 8:
                YA1 ya1 = (YA1) this.P;
                ya1.setPositionProvider((InterfaceC2754aB1) this.Q);
                ya1.n();
                return new C1565Pb(0);
            case 9:
                C7365sc c7365sc = (C7365sc) this.P;
                Choreographer.FrameCallback frameCallback = (Choreographer.FrameCallback) this.Q;
                synchronized (c7365sc.Q) {
                    c7365sc.S.remove(frameCallback);
                }
                return C0589Fq2.a;
            case 10:
                ((Choreographer) ((C7865uc) this.P).O).removeFrameCallback((Choreographer.FrameCallback) this.Q);
                return C0589Fq2.a;
            case 11:
                ((UD0) this.P).b0(((InterfaceC0216Cb1) obj).k((InterfaceC0216Cb1) this.Q));
                return C0589Fq2.a;
            case 12:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                float h = ((C3822eS) this.Q).c.h();
                abstractC8443wv1.getClass();
                long a = MX2.a(0, 0);
                AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) this.P;
                AbstractC8443wv1.a(abstractC8443wv1, abstractC8693xv1);
                abstractC8693xv1.p0(C8454wy0.c(a, abstractC8693xv1.R), h, null);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                InterfaceC1205Lo2 interfaceC1205Lo2 = (InterfaceC1205Lo2) obj;
                C3115bd c3115bd = (C3115bd) this.P;
                J92 j92 = (J92) c3115bd.d.e(interfaceC1205Lo2.a());
                long j = j92 != null ? ((C0411Dy0) j92.getValue()).a : 0L;
                J92 j922 = (J92) c3115bd.d.e(interfaceC1205Lo2.c());
                long j2 = j922 != null ? ((C0411Dy0) j922.getValue()).a : 0L;
                C6466p02 c6466p02 = (C6466p02) ((C2864ad) this.Q).c.getValue();
                if (c6466p02 != null) {
                    InterfaceC6113nb0 interfaceC6113nb0 = (InterfaceC6113nb0) c6466p02.b.j(new C0411Dy0(j), new C0411Dy0(j2));
                    if (interfaceC6113nb0 != null) {
                        return interfaceC6113nb0;
                    }
                }
                return AbstractC4833iT2.o(0.0f, 0.0f, null, 7);
            case TYPE_ENUM_VALUE:
                boolean z2 = !((Boolean) ((InterfaceC0543Ff0) this.P).l((String) obj)).booleanValue();
                Boolean valueOf = Boolean.valueOf(z2);
                if (z2) {
                    ((SG1) this.Q).N++;
                }
                return valueOf;
            case 15:
                AbstractC8443wv1.i((AbstractC8443wv1) obj, (AbstractC8693xv1) this.P, 0, 0, ((C2453Xp) this.Q).a0, 4);
                return C0589Fq2.a;
            case 16:
                WD0 wd0 = (WD0) obj;
                wd0.b();
                InterfaceC2712a10.j(wd0, ((C2910ao1) this.P).a, (AbstractC1321Ms) this.Q, 0.0f, null, 60);
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                WD0 wd02 = (WD0) obj;
                wd02.b();
                InterfaceC2712a10.j(wd02, (InterfaceC5424kq1) this.P, (AbstractC1321Ms) this.Q, 0.0f, null, 60);
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                ((C2253Vr) this.P).a.n((C6572pR) this.Q);
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C5430ks c5430ks = (C5430ks) this.P;
                Object obj2 = c5430ks.O;
                C5179js c5179js = (C5179js) this.Q;
                synchronized (obj2) {
                    c5430ks.Q.remove(c5179js);
                    if (c5430ks.Q.isEmpty()) {
                        c5430ks.S.set(0);
                    }
                }
                return C0589Fq2.a;
            case 20:
                BrowserActivity browserActivity = (BrowserActivity) this.P;
                AbstractC5463l0 abstractC5463l0 = browserActivity.i0.h().c;
                ((C9024zF0) obj).p(abstractC5463l0.d(), new C1457Oa(i2, abstractC5463l0), new C1457Oa(5, abstractC5463l0), new C5802mM(new C9179zs(abstractC5463l0, browserActivity, (InterfaceC0439Ef0) this.Q, 0), true, -632812321));
                return C0589Fq2.a;
            case 21:
                String str = (String) obj;
                return AT0.i("- ", str, " (", AbstractC5894mj.g(new File(((C6544pK) this.P).e.d(((FI) this.Q).a), str).length(), BI.c(str) ? " chars" : " bytes, code nahi"), ")");
            case 22:
                KeyEvent keyEvent = ((C4257gB0) obj).a;
                if (((C7032rH0) this.P).a() == EnumC2438Xl0.O && keyEvent.getKeyCode() == 4 && AbstractC6103nY2.a(AbstractC4508hB0.l(keyEvent), 1)) {
                    ((C8900yk2) this.Q).g(null);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 23:
                E7 e7 = (E7) this.P;
                HR2.c(e7, (OA1) obj);
                C3356ca2 c3356ca2 = AbstractC3560dP.q;
                G00 g00 = (G00) this.Q;
                float a2 = ((InterfaceC5194jv2) AbstractC8216w03.b(g00, c3356ca2)).a();
                long d = AbstractC8824yR2.d(a2, a2);
                if (C1224Lt2.b(d) <= 0.0f || C1224Lt2.c(d) <= 0.0f) {
                    EX2.e("maximumVelocity should be a positive value. You specified=" + ((Object) C1224Lt2.g(d)));
                    throw null;
                }
                float b = C1224Lt2.b(d);
                C7726u30 c7726u30 = (C7726u30) e7.P;
                float b2 = c7726u30.b(b);
                float c2 = C1224Lt2.c(d);
                C7726u30 c7726u302 = (C7726u30) e7.N;
                long d2 = AbstractC8824yR2.d(b2, c7726u302.b(c2));
                AbstractC6140ni.t((EU[]) c7726u30.e, null);
                c7726u30.d = 0;
                AbstractC6140ni.t((EU[]) c7726u302.e, null);
                c7726u302.d = 0;
                e7.O = 0L;
                InterfaceC5262kC interfaceC5262kC = g00.g0;
                if (interfaceC5262kC != null) {
                    M00 m00 = N00.a;
                    interfaceC5262kC.o(new C5464l00(AbstractC8824yR2.d(Float.isNaN(C1224Lt2.b(d2)) ? 0.0f : C1224Lt2.b(d2), Float.isNaN(C1224Lt2.c(d2)) ? 0.0f : C1224Lt2.c(d2))));
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                long j3 = ((C4962j00) obj).a;
                R00 r00 = (R00) this.Q;
                long j4 = r00.p0 ? C7891ui1.j(-1.0f, j3) : C7891ui1.j(1.0f, j3);
                EnumC2135Un1 enumC2135Un1 = r00.l0;
                M00 m002 = N00.a;
                ((C8249w9) this.P).a(enumC2135Un1 == EnumC2135Un1.N ? C7891ui1.f(j4) : C7891ui1.e(j4));
                return C0589Fq2.a;
            case 25:
                return new C5667lo2((String) this.P, (List) this.Q, (InterfaceC7666to2) obj);
            case 26:
                InterfaceC8222w20 interfaceC8222w20 = (InterfaceC8222w20) obj;
                String str2 = ((InterfaceC8222w20) this.P) == interfaceC8222w20 ? " > " : "   ";
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                ((C6510pB1) this.Q).getClass();
                if (interfaceC8222w20 instanceof EL) {
                    StringBuilder sb2 = new StringBuilder("CommitTextCommand(text.length=");
                    EL el = (EL) interfaceC8222w20;
                    sb2.append(el.a.N.length());
                    sb2.append(", newCursorPosition=");
                    concat = AbstractC5894mj.l(sb2, el.b, ')');
                } else if (interfaceC8222w20 instanceof C7335sU1) {
                    StringBuilder sb3 = new StringBuilder("SetComposingTextCommand(text.length=");
                    C7335sU1 c7335sU1 = (C7335sU1) interfaceC8222w20;
                    sb3.append(c7335sU1.a.N.length());
                    sb3.append(", newCursorPosition=");
                    concat = AbstractC5894mj.l(sb3, c7335sU1.b, ')');
                } else if (interfaceC8222w20 instanceof C7085rU1) {
                    concat = interfaceC8222w20.toString();
                } else if (interfaceC8222w20 instanceof GW) {
                    concat = interfaceC8222w20.toString();
                } else if (interfaceC8222w20 instanceof HW) {
                    concat = interfaceC8222w20.toString();
                } else if (interfaceC8222w20 instanceof C7585tU1) {
                    concat = interfaceC8222w20.toString();
                } else if (interfaceC8222w20 instanceof C5613lb0) {
                    ((C5613lb0) interfaceC8222w20).getClass();
                    concat = "FinishComposingTextCommand()";
                } else if (interfaceC8222w20 instanceof FW) {
                    ((FW) interfaceC8222w20).getClass();
                    concat = "DeleteAllCommand()";
                } else {
                    String b3 = AbstractC5784mH1.a(interfaceC8222w20.getClass()).b();
                    if (b3 == null) {
                        b3 = "{anonymous EditCommand}";
                    }
                    concat = "Unknown EditCommand: ".concat(b3);
                }
                sb.append(concat);
                return sb.toString();
            case 27:
                return new O2(new ViewOnAttachStateChangeListenerC8488x60((View) this.P, (InterfaceC0439Ef0) this.Q), i);
            case 28:
                InterfaceC7188ru0 interfaceC7188ru0 = (InterfaceC7188ru0) obj;
                Context context3 = (Context) this.P;
                C6458oz c6458oz = (C6458oz) this.Q;
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (!c6458oz.f && elapsedRealtime - c6458oz.g >= 250) {
                        c6458oz.g = elapsedRealtime;
                        D70 b4 = D70.m.b(context3);
                        if (b4 != null) {
                            try {
                                rk1 = interfaceC7188ru0.A();
                            } catch (Throwable th2) {
                                rk1 = new RK1(th2);
                            }
                            if (rk1 instanceof RK1) {
                                rk1 = null;
                            }
                            Bitmap bitmap = (Bitmap) rk1;
                            if (bitmap == null) {
                                createBitmap = null;
                            } else {
                                int a3 = interfaceC7188ru0.p().a();
                                if (a3 == 0) {
                                    createBitmap = bitmap;
                                } else {
                                    Matrix matrix = new Matrix();
                                    matrix.postRotate(a3);
                                    createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
                                    if (createBitmap != bitmap) {
                                        bitmap.recycle();
                                    }
                                }
                            }
                            if (createBitmap != null) {
                                try {
                                    if (c6458oz.a == 2) {
                                        ArrayList b5 = D70.b(b4, createBitmap, c6458oz.e);
                                        M92 m92 = c6458oz.h;
                                        do {
                                            value3 = m92.getValue();
                                            c8707xz = (C8707xz) value3;
                                            arrayList = new ArrayList(UK.t(b5, 10));
                                            Iterator it = b5.iterator();
                                            while (it.hasNext()) {
                                                arrayList.add(AbstractC8992z70.j(context3, (C70) it.next()));
                                            }
                                        } while (!m92.h(value3, C8707xz.a(c8707xz, null, 0, 0, 0.0f, false, null, arrayList, null, 191)));
                                    } else {
                                        J70 j70 = c6458oz.d;
                                        G70 a4 = j70.a(D70.c(b4, createBitmap), createBitmap.getWidth(), createBitmap.getHeight(), elapsedRealtime);
                                        if (a4 instanceof E70) {
                                            M92 m922 = c6458oz.h;
                                            do {
                                                value2 = m922.getValue();
                                            } while (!m922.h(value2, C8707xz.a((C8707xz) value2, null, 0, ((E70) a4).a, j70.h, j70.i, null, null, null, 227)));
                                        } else if (a4 instanceof F70) {
                                            j70.b(b4.d(createBitmap, ((F70) a4).a), ((F70) a4).b, elapsedRealtime);
                                            M92 m923 = c6458oz.h;
                                            do {
                                                value = m923.getValue();
                                            } while (!m923.h(value, C8707xz.a((C8707xz) value, j70.a, j70.b.size(), 0, 0.0f, true, null, null, null, 224)));
                                            if (j70.a != I70.O) {
                                                c = 0;
                                            }
                                            if (c != 0) {
                                                AbstractC8992z70.i(c6458oz, j70);
                                            }
                                        }
                                    }
                                    createBitmap.recycle();
                                } finally {
                                }
                            }
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        File file = W5.a;
                        String simpleName = th3.getClass().getSimpleName();
                        String message = th3.getMessage();
                        W5.c("FACE capture frame failed " + simpleName + ": " + (message != null ? AbstractC1564Pa2.p0(120, message) : null));
                    } finally {
                        interfaceC7188ru0.close();
                    }
                }
                interfaceC7188ru0.close();
                return C0589Fq2.a;
            default:
                InterfaceC7188ru0 interfaceC7188ru02 = (InterfaceC7188ru0) obj;
                Context context4 = (Context) this.P;
                QL0 ql0 = (QL0) this.Q;
                try {
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    if (elapsedRealtime2 - ql0.e >= 250 && !((SL0) ql0.h.getValue()).a.a()) {
                        ql0.e = elapsedRealtime2;
                        D70 b6 = D70.m.b(context4);
                        if (b6 != null) {
                            try {
                                rk12 = interfaceC7188ru02.A();
                            } catch (Throwable th4) {
                                rk12 = new RK1(th4);
                            }
                            if (rk12 instanceof RK1) {
                                rk12 = null;
                            }
                            Bitmap bitmap2 = (Bitmap) rk12;
                            if (bitmap2 == null) {
                                createBitmap2 = null;
                            } else {
                                int a5 = interfaceC7188ru02.p().a();
                                if (a5 == 0) {
                                    createBitmap2 = bitmap2;
                                } else {
                                    int width = bitmap2.getWidth();
                                    int height = bitmap2.getHeight();
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postRotate(a5);
                                    createBitmap2 = Bitmap.createBitmap(bitmap2, 0, 0, width, height, matrix2, true);
                                    if (createBitmap2 != bitmap2) {
                                        bitmap2.recycle();
                                    }
                                }
                            }
                            if (createBitmap2 != null) {
                                try {
                                    C1827Ro1 d3 = BQ2.d(ql0.d, D70.b(b6, createBitmap2, ql0.c));
                                    if (d3.a() && elapsedRealtime2 - ql0.g > 1000) {
                                        ql0.g = elapsedRealtime2;
                                        int width2 = createBitmap2.getWidth();
                                        int height2 = createBitmap2.getHeight();
                                        Matrix matrix3 = new Matrix();
                                        matrix3.preScale(-1.0f, 1.0f);
                                        Bitmap createBitmap3 = Bitmap.createBitmap(createBitmap2, 0, 0, width2, height2, matrix3, true);
                                        ql0.f = C8356wZ2.z(createBitmap3, 0, 6);
                                        createBitmap3.recycle();
                                    }
                                    synchronized (ql0.a) {
                                        ql0.b.a(d3, SystemClock.elapsedRealtime());
                                        ql0.a();
                                    }
                                    createBitmap2.recycle();
                                } finally {
                                }
                            }
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        File file2 = W5.a;
                        String simpleName2 = th5.getClass().getSimpleName();
                        String message2 = th5.getMessage();
                        W5.c("FACELOCK frame failed " + simpleName2 + ": " + (message2 != null ? AbstractC1564Pa2.p0(100, message2) : null));
                    } finally {
                        interfaceC7188ru02.close();
                    }
                }
                return C0589Fq2.a;
        }
    }
}
