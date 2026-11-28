package defpackage;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.Toolbar;
import com.getmaya.android.core.engine.turn.TurnNative;
import com.getmaya.android.ui.UnlockActivity;
import com.getmaya.android.ui.facelock.WatchmanActivity;
import com.google.crypto.tink.subtle.Base64;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final /* synthetic */ class WB1 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;

    public /* synthetic */ WB1(InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.N = 6;
        C6745q72 c6745q72 = C6745q72.a;
        this.O = interfaceC0543Ff0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        AD0 ad0;
        boolean z;
        long j;
        float[] c;
        Boolean bool;
        long[] jArr;
        C1905Si c1905Si = null;
        r1 = null;
        Boolean bool2 = null;
        c1905Si = null;
        switch (this.N) {
            case 0:
                ((ZB1) this.O).o();
                return;
            case 1:
                IC1 ic1 = (IC1) this.O;
                int i = ic1.O;
                BI0 bi0 = ic1.S;
                if (i == 0) {
                    ic1.P = true;
                    bi0.d(EnumC5787mI0.ON_PAUSE);
                }
                if (ic1.N == 0 && ic1.P) {
                    bi0.d(EnumC5787mI0.ON_STOP);
                    ic1.Q = true;
                    return;
                }
                return;
            case 2:
                if (KX.a.b(AbstractC5838mV.class) != null) {
                    EF1.q((V30) this.O);
                    return;
                }
                return;
            case 3:
                C8549xL1.setRippleState$lambda$2((C8549xL1) this.O);
                return;
            case 4:
                C4392gj c4392gj = (C4392gj) ((CP) this.O).O;
                c4392gj.q = true;
                if (c4392gj.g == 2) {
                    c4392gj.a();
                    return;
                }
                return;
            case 5:
                View view = (View) this.O;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 6:
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.O;
                if (C6745q72.f == null && C6745q72.e == null && (context = C6745q72.d) != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    try {
                        C1905Si a = AbstractC6245o72.a(context);
                        if (a.O >= 0) {
                            C6745q72 c6745q72 = C6745q72.a;
                            ad0 = C6745q72.a(context, interfaceC0543Ff0);
                        } else {
                            interfaceC0543Ff0.l("HASI head off: no embedding output");
                            ad0 = null;
                        }
                        C6745q72.g = ad0;
                        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                        Object obj = C6745q72.g;
                        if (obj == null) {
                            obj = "yamnet";
                        }
                        interfaceC0543Ff0.l("HASI model ready ms=" + currentTimeMillis2 + " scorer=" + obj);
                        c1905Si = a;
                    } catch (C8863yb1 e) {
                        interfaceC0543Ff0.l("HASI model waits: " + e.getMessage());
                    } catch (Throwable th) {
                        String simpleName = th.getClass().getSimpleName();
                        String message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        C6745q72.e = AbstractC1564Pa2.p0(160, simpleName + ": " + message);
                        String str = C6745q72.e;
                        StringBuilder sb = new StringBuilder("HASI model unavailable: ");
                        sb.append(str);
                        interfaceC0543Ff0.l(sb.toString());
                    }
                    C6745q72.f = c1905Si;
                }
                String str2 = C6745q72.f != null ? "ready" : C6745q72.e != null ? "unavailable" : "waits";
                C6909qm2 c6909qm2 = C6909qm2.a;
                boolean z2 = C6909qm2.c("heardSoundsNote", new C1727Qp1[0]) == null;
                r2 = C6909qm2.c("heardSoundsTurn", new C1727Qp1[0]) == null;
                String str3 = C6909qm2.e;
                StringBuilder sb2 = new StringBuilder("bundle_note=");
                sb2.append(!z2);
                sb2.append(" bundle_turn=");
                sb2.append(!r2);
                sb2.append(" bundle=");
                sb2.append(str3);
                interfaceC0543Ff0.l("HASI session model=" + str2 + " " + sb2.toString());
                return;
            case 7:
                R72 r72 = (R72) this.O;
                try {
                    synchronized (r72.e) {
                        try {
                            int min = Math.min(r72.i, Math.min(r72.h, 160000));
                            r72.i = 0;
                            z = r72.q;
                            r72.q = false;
                            j = r72.j;
                            c = min <= 0 ? new float[0] : r72.c(min);
                        } finally {
                        }
                    }
                    r72.a(c, j, true, z);
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 8:
                ((C2196Vc2) this.O).b();
                return;
            case 9:
                C3869ed2 c3869ed2 = (C3869ed2) ((C0556Fi1) this.O).Q;
                if (c3869ed2 != null) {
                    for (V v : c3869ed2.values()) {
                        v.getClass();
                        AbstractC2811aP2.a();
                        v.d();
                        v.o = true;
                    }
                    return;
                }
                return;
            case 10:
                ((C6958qz) this.O).c();
                return;
            case 11:
                C8626xe2 c8626xe2 = (C8626xe2) this.O;
                c8626xe2.g(c8626xe2);
                return;
            case 12:
                C8876ye2.r((C8876ye2) this.O);
                return;
            case TYPE_UINT32_VALUE:
                C1500Ok2 c1500Ok2 = (C1500Ok2) this.O;
                c1500Ok2.n = null;
                C2199Vd1 c2199Vd1 = c1500Ok2.m;
                int i2 = c2199Vd1.P;
                if (i2 > 0) {
                    Object[] objArr = c2199Vd1.N;
                    bool = null;
                    int i3 = 0;
                    do {
                        EnumC1396Nk2 enumC1396Nk2 = (EnumC1396Nk2) objArr[i3];
                        int ordinal = enumC1396Nk2.ordinal();
                        if (ordinal == 0) {
                            bool2 = Boolean.TRUE;
                        } else if (ordinal != 1) {
                            if ((ordinal == 2 || ordinal == 3) && !TX2.b(bool2, Boolean.FALSE)) {
                                bool = Boolean.valueOf(enumC1396Nk2 == EnumC1396Nk2.P);
                            }
                            i3++;
                        } else {
                            bool2 = Boolean.FALSE;
                        }
                        bool = bool2;
                        i3++;
                    } while (i3 < i2);
                } else {
                    bool = null;
                }
                c2199Vd1.h();
                boolean b = TX2.b(bool2, Boolean.TRUE);
                C4526hF2 c4526hF2 = c1500Ok2.b;
                if (b) {
                    ((InputMethodManager) ((InterfaceC6021nE0) c4526hF2.P).getValue()).restartInput((View) c4526hF2.O);
                }
                if (bool != null) {
                    if (bool.booleanValue()) {
                        ((C0123Be0) ((C2258Vs0) c4526hF2.Q).O).m();
                    } else {
                        ((C0123Be0) ((C2258Vs0) c4526hF2.Q).O).g();
                    }
                }
                if (TX2.b(bool2, Boolean.FALSE)) {
                    ((InputMethodManager) ((InterfaceC6021nE0) c4526hF2.P).getValue()).restartInput((View) c4526hF2.O);
                    return;
                }
                return;
            case TYPE_ENUM_VALUE:
                C2028Tm2 c2028Tm2 = ((Toolbar) this.O).z0;
                U81 u81 = c2028Tm2 != null ? c2028Tm2.O : null;
                if (u81 != null) {
                    u81.collapseActionView();
                    return;
                }
                return;
            case 15:
                ((C8170vp2) this.O).getClass();
                while (true) {
                    AtomicReference atomicReference = C8170vp2.Q;
                    C7920up2 c7920up2 = (C7920up2) atomicReference.getAndSet(null);
                    if (c7920up2 == null) {
                        AtomicBoolean atomicBoolean = C8170vp2.R;
                        atomicBoolean.set(false);
                        if (atomicReference.get() == null || !atomicBoolean.compareAndSet(false, true)) {
                            return;
                        }
                    } else {
                        C3472d3 c3472d3 = C8170vp2.O;
                        if (c3472d3 != null) {
                            long nanoTime = System.nanoTime();
                            try {
                                jArr = ((C0556Fi1) c3472d3.c).p(c7920up2.b, c7920up2.a);
                            } catch (Throwable unused2) {
                                jArr = null;
                            }
                            if (jArr != null) {
                                float nativeScore = TurnNative.nativeScore(c3472d3.a, jArr);
                                if (nativeScore >= 0.0f) {
                                    c7920up2.c.j(Float.valueOf(nativeScore), Long.valueOf((System.nanoTime() - nanoTime) / 1000000));
                                }
                            }
                        }
                    }
                }
                break;
            case 16:
                C5435kt0 c5435kt0 = UnlockActivity.O;
                ((UnlockActivity) this.O).a("stood aside");
                return;
            case TYPE_SINT32_VALUE:
                ((C0397Du2) this.O).o();
                return;
            case TYPE_SINT64_VALUE:
                ((C2165Uv) ((C1017Jt2) this.O).Y).b(null);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C2584Yv2 c2584Yv2 = (C2584Yv2) this.O;
                AtomicBoolean atomicBoolean2 = c2584Yv2.d;
                while (true) {
                    try {
                        byte[] bArr = (byte[]) c2584Yv2.c.poll();
                        if (bArr == null) {
                            return;
                        } else {
                            c2584Yv2.a(bArr);
                        }
                    } finally {
                        atomicBoolean2.set(false);
                    }
                }
            case 20:
                ((WatchmanActivity) this.O).finish();
                return;
            default:
                ((NM1) this.O).c();
                return;
        }
    }

    public /* synthetic */ WB1(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }
}
