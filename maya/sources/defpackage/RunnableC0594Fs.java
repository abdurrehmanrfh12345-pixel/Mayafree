package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.widget.Toast;
import java.io.Serializable;
import java.util.Map;

/* renamed from: Fs, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0594Fs implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ RunnableC0594Fs(int i, C8337wV c8337wV, CB2 cb2) {
        this.N = 5;
        this.O = i;
        this.P = c8337wV;
        this.Q = cb2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7926ur0 l;
        InterfaceC0959Jf0 interfaceC0959Jf0;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        switch (this.N) {
            case 0:
                Object[] objArr = {(String) this.Q};
                Context context = (Context) this.P;
                Toast.makeText(context, AbstractC8320wQ2.h(context, this.O, objArr), 1).show();
                return;
            case 1:
                ((CameraCaptureSession.CaptureCallback) ((C5946mw) this.P).b).onCaptureSequenceAborted((CameraCaptureSession) this.Q, this.O);
                return;
            case 2:
                ((C8949yx) this.P).a.onError((CameraDevice) this.Q, this.O);
                return;
            case 3:
                Object obj = ((C2711a1) this.Q).N;
                C3297cM c3297cM = (C3297cM) this.P;
                String str = (String) c3297cM.a.get(Integer.valueOf(this.O));
                if (str == null) {
                    return;
                }
                K2 k2 = (K2) c3297cM.e.get(str);
                if ((k2 != null ? k2.a : null) == null) {
                    c3297cM.g.remove(str);
                    c3297cM.f.put(str, obj);
                    return;
                } else {
                    N2 n2 = k2.a;
                    if (c3297cM.d.remove(str)) {
                        n2.f(obj);
                        return;
                    }
                    return;
                }
            case 4:
                ((C3297cM) this.P).a(this.O, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) this.Q));
                return;
            case 5:
                int i = this.O;
                C8337wV c8337wV = (C8337wV) this.P;
                CB2 cb2 = (CB2) this.Q;
                if (i == c8337wV.g.get() && c8337wV.h && System.currentTimeMillis() - c8337wV.i >= 4000) {
                    try {
                        ((C3271cF1) cb2).j("{\"type\":\"KeepAlive\"}");
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            case 6:
                ((IX) this.P).b.b(this.O, (Serializable) this.Q);
                return;
            case 7:
                C8176vr0 c8176vr0 = (C8176vr0) this.P;
                C6495p72 c6495p72 = (C6495p72) this.Q;
                int i2 = this.O;
                if (c8176vr0.V || c8176vr0.W) {
                    return;
                }
                InterfaceC0543Ff0 interfaceC0543Ff02 = AbstractC2442Xm0.a;
                try {
                    c8176vr0.j(c6495p72, i2, false);
                    return;
                } catch (Throwable unused2) {
                    return;
                }
            default:
                C8176vr0 c8176vr02 = (C8176vr0) this.P;
                byte[] bArr = (byte[]) this.Q;
                int i3 = this.O;
                try {
                    if (!c8176vr02.V && !c8176vr02.W && (l = c8176vr02.l(bArr, false, null)) != null) {
                        boolean z = DU2.b(l.a, l.b, l.c, c8176vr02.N.e()) == 1;
                        boolean z2 = i3 != 0 && c8176vr02.s == i3;
                        if (z2) {
                            if (z) {
                                Map map = AbstractC0054An.a;
                                c8176vr02.v = AbstractC0054An.f(l.a).size();
                            }
                            c8176vr02.x = ((Number) c8176vr02.c.a()).longValue();
                            c8176vr02.w++;
                            int i4 = c8176vr02.z;
                            if (i4 >= 0 && bArr.length >= i4) {
                                c8176vr02.z = -1;
                                C0123Be0 c0123Be0 = AbstractC6914qo.a;
                                if (i3 > 0 && (interfaceC0543Ff0 = AbstractC6914qo.g) != null) {
                                    interfaceC0543Ff0.l(Integer.valueOf(i3));
                                }
                            }
                        }
                        if (z && !c8176vr02.V && !c8176vr02.W) {
                            c8176vr02.a.d(l.a);
                        }
                        if (z && z2 && !c8176vr02.V && !c8176vr02.W) {
                            C0123Be0 c0123Be02 = AbstractC6914qo.a;
                            String str2 = l.a;
                            if (i3 > 0 && (interfaceC0959Jf0 = AbstractC6914qo.h) != null) {
                                interfaceC0959Jf0.j(Integer.valueOf(i3), str2);
                            }
                        }
                    }
                    return;
                } finally {
                    c8176vr02.J.set(false);
                }
        }
    }

    public /* synthetic */ RunnableC0594Fs(Object obj, int i, Object obj2, int i2) {
        this.N = i2;
        this.P = obj;
        this.O = i;
        this.Q = obj2;
    }

    public /* synthetic */ RunnableC0594Fs(Object obj, Object obj2, int i, int i2) {
        this.N = i2;
        this.P = obj;
        this.Q = obj2;
        this.O = i;
    }
}
