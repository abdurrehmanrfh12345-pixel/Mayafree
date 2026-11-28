package defpackage;

import android.graphics.Rect;
import android.media.MediaCodecInfo;
import android.view.FocusFinder;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class U9 extends AbstractC1790Rf0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U9(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.V = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008c  */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.Object, QG1] */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        Boolean bool;
        Object rk1;
        EL el;
        int f;
        boolean z;
        Integer valueOf;
        boolean z2 = true;
        boolean z3 = false;
        r2 = false;
        r2 = false;
        boolean z4 = false;
        z3 = false;
        z3 = false;
        switch (this.V) {
            case 0:
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) obj;
                C2199Vd1 c2199Vd1 = ((C4105fa) this.O).d1;
                if (!c2199Vd1.i(interfaceC0439Ef0)) {
                    c2199Vd1.c(interfaceC0439Ef0);
                }
                return C0589Fq2.a;
            case 1:
                int i = ((C8866yc0) obj).a;
                C4105fa c4105fa = (C4105fa) this.O;
                c4105fa.getClass();
                if (!C8866yc0.a(i, 7) && !C8866yc0.a(i, 8)) {
                    Integer d = IQ2.d(i);
                    if (d == null) {
                        throw new IllegalStateException("Invalid focus direction".toString());
                    }
                    int intValue = d.intValue();
                    WF1 t = c4105fa.t();
                    Rect f2 = t != null ? VU2.f(t) : null;
                    FocusFinder focusFinder = FocusFinder.getInstance();
                    View findNextFocus = f2 == null ? focusFinder.findNextFocus(c4105fa, c4105fa.findFocus(), intValue) : focusFinder.findNextFocusFromRect(c4105fa, f2, intValue);
                    if (findNextFocus != null) {
                        z3 = IQ2.c(findNextFocus, Integer.valueOf(intValue), f2);
                    }
                }
                return Boolean.valueOf(z3);
            case 2:
                C4059fO1 c4059fO1 = (C4059fO1) obj;
                ((C3057bO1) this.O).getClass();
                HashMap hashMap = C3057bO1.d;
                synchronized (hashMap) {
                    try {
                        String str = c4059fO1.b + "x" + c4059fO1.c + "@" + c4059fO1.d;
                        Object obj2 = hashMap.get(str);
                        Object obj3 = obj2;
                        if (obj2 == null) {
                            C3057bO1 c3057bO1 = C3057bO1.a;
                            List list = (List) C3057bO1.b.getValue();
                            if (!list.isEmpty()) {
                                if (C3057bO1.c) {
                                    if (c4059fO1.a() <= 1600) {
                                    }
                                }
                                if (!list.isEmpty()) {
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        try {
                                            rk1 = Boolean.valueOf(((MediaCodecInfo) it.next()).getCapabilitiesForType("video/avc").getVideoCapabilities().areSizeAndRateSupported(c4059fO1.b, c4059fO1.c, c4059fO1.d));
                                        } catch (Throwable th) {
                                            rk1 = new RK1(th);
                                        }
                                        Boolean bool2 = Boolean.FALSE;
                                        boolean z5 = rk1 instanceof RK1;
                                        Object obj4 = rk1;
                                        if (z5) {
                                            obj4 = bool2;
                                        }
                                        if (((Boolean) obj4).booleanValue()) {
                                            Boolean valueOf2 = Boolean.valueOf(z2);
                                            hashMap.put(str, valueOf2);
                                            obj3 = valueOf2;
                                        }
                                    }
                                }
                            }
                            z2 = false;
                            Boolean valueOf22 = Boolean.valueOf(z2);
                            hashMap.put(str, valueOf22);
                            obj3 = valueOf22;
                        }
                        bool = (Boolean) obj3;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return bool;
            case 3:
                String str2 = (String) obj;
                ((FT) this.O).getClass();
                try {
                    return AbstractC1250Ma0.k(new File(str2));
                } catch (Throwable unused) {
                    return null;
                }
            case 4:
                int i2 = ((C8866yc0) obj).a;
                ViewTreeObserverOnGlobalFocusChangeListenerC0011Ac0 viewTreeObserverOnGlobalFocusChangeListenerC0011Ac0 = (ViewTreeObserverOnGlobalFocusChangeListenerC0011Ac0) this.O;
                viewTreeObserverOnGlobalFocusChangeListenerC0011Ac0.getClass();
                View d2 = DQ2.d(viewTreeObserverOnGlobalFocusChangeListenerC0011Ac0);
                return (d2.isFocused() || d2.hasFocus()) ? C1466Oc0.b : IQ2.c(d2, IQ2.d(i2), DQ2.c(((C4105fa) AbstractC4793iJ2.h(viewTreeObserverOnGlobalFocusChangeListenerC0011Ac0)).getFocusOwner(), (View) AbstractC4793iJ2.h(viewTreeObserverOnGlobalFocusChangeListenerC0011Ac0), d2)) ? C1466Oc0.b : C1466Oc0.c;
            case 5:
                int i3 = ((C8866yc0) obj).a;
                ViewTreeObserverOnGlobalFocusChangeListenerC0011Ac0 viewTreeObserverOnGlobalFocusChangeListenerC0011Ac02 = (ViewTreeObserverOnGlobalFocusChangeListenerC0011Ac0) this.O;
                viewTreeObserverOnGlobalFocusChangeListenerC0011Ac02.getClass();
                View d3 = DQ2.d(viewTreeObserverOnGlobalFocusChangeListenerC0011Ac02);
                if (!d3.hasFocus()) {
                    return C1466Oc0.b;
                }
                InterfaceC0843Ic0 focusOwner = ((C4105fa) AbstractC4793iJ2.h(viewTreeObserverOnGlobalFocusChangeListenerC0011Ac02)).getFocusOwner();
                View view = (View) AbstractC4793iJ2.h(viewTreeObserverOnGlobalFocusChangeListenerC0011Ac02);
                if (!(d3 instanceof ViewGroup)) {
                    if (view.requestFocus()) {
                        return C1466Oc0.b;
                    }
                    throw new IllegalStateException("host view did not take focus".toString());
                }
                Rect c = DQ2.c(focusOwner, view, d3);
                Integer d4 = IQ2.d(i3);
                int intValue2 = d4 != null ? d4.intValue() : 130;
                FocusFinder focusFinder2 = FocusFinder.getInstance();
                View view2 = viewTreeObserverOnGlobalFocusChangeListenerC0011Ac02.a0;
                View findNextFocus2 = view2 != null ? focusFinder2.findNextFocus((ViewGroup) view, view2, intValue2) : focusFinder2.findNextFocusFromRect((ViewGroup) view, c, intValue2);
                if (findNextFocus2 != null && DQ2.b(d3, findNextFocus2)) {
                    findNextFocus2.requestFocus(intValue2, c);
                    return C1466Oc0.c;
                }
                if (view.requestFocus()) {
                    return C1466Oc0.b;
                }
                throw new IllegalStateException("host view did not take focus".toString());
            case 6:
                C4921iq c4921iq = (C4921iq) this.O;
                Integer num = (Integer) c4921iq.c.get((String) obj);
                return Integer.valueOf(num != null ? c4921iq.f.a[num.intValue()] : 0);
            case 7:
                C4921iq c4921iq2 = (C4921iq) this.O;
                Integer num2 = (Integer) c4921iq2.c.get((String) obj);
                return Integer.valueOf(num2 != null ? c4921iq2.f.a[num2.intValue()] : 0);
            case 8:
                ((InterfaceC2074Ty0) this.O).b((Throwable) obj);
                return C0589Fq2.a;
            case 9:
                C1363Nc1.a((C1363Nc1) this.O, (C5687lt2) obj);
                return C0589Fq2.a;
            case 10:
                C1363Nc1.a((C1363Nc1) this.O, (C5687lt2) obj);
                return C0589Fq2.a;
            case 11:
                ((C7447sw1) ((InterfaceC0259Cm0) this.O)).a(((C0363Dm0) obj).a);
                return C0589Fq2.a;
            case 12:
                ((C7447sw1) ((InterfaceC0259Cm0) this.O)).a(((C0363Dm0) obj).a);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                ((C7447sw1) ((InterfaceC0259Cm0) this.O)).a(((C0363Dm0) obj).a);
                return C0589Fq2.a;
            default:
                KeyEvent keyEvent = ((C4257gB0) obj).a;
                C5651lk2 c5651lk2 = (C5651lk2) this.O;
                c5651lk2.getClass();
                if (keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar())) {
                    C6088nV c6088nV = c5651lk2.i;
                    c6088nV.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        c6088nV.a = Integer.valueOf(unicodeChar & Reader.READ_DONE);
                        valueOf = null;
                    } else {
                        Integer num3 = c6088nV.a;
                        if (num3 != null) {
                            c6088nV.a = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num3.intValue(), unicodeChar);
                            valueOf = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                valueOf = null;
                            }
                            if (valueOf == null) {
                                valueOf = Integer.valueOf(unicodeChar);
                            }
                        } else {
                            valueOf = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (valueOf != null) {
                        el = new EL(new StringBuilder().appendCodePoint(valueOf.intValue()).toString(), 1);
                        C4654hl2 c4654hl2 = c5651lk2.f;
                        boolean z6 = c5651lk2.d;
                        if (el == null) {
                            if (z6) {
                                c5651lk2.a(Collections.singletonList(el));
                                c4654hl2.a = null;
                            } else {
                                z2 = false;
                            }
                            z4 = z2;
                        } else if (AbstractC6103nY2.a(AbstractC4508hB0.l(keyEvent), 2) && (f = c5651lk2.j.f(keyEvent)) != 0) {
                            switch (f) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case TYPE_UINT32_VALUE:
                                case TYPE_ENUM_VALUE:
                                case 15:
                                case 16:
                                case TYPE_SINT32_VALUE:
                                case 26:
                                case 27:
                                case 28:
                                case 29:
                                case 30:
                                case 31:
                                case 32:
                                case 33:
                                case 34:
                                case 35:
                                case 36:
                                case 37:
                                case 38:
                                case 39:
                                case 40:
                                case 41:
                                case 42:
                                case 43:
                                    z = false;
                                    break;
                                case TYPE_SINT64_VALUE:
                                case Base64.Encoder.LINE_GROUPS /* 19 */:
                                case 20:
                                case 21:
                                case 22:
                                case 23:
                                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                                case 25:
                                case 44:
                                case 45:
                                case 46:
                                case 47:
                                case ZT2.f /* 48 */:
                                    z = true;
                                    break;
                                default:
                                    throw null;
                            }
                            if (!z || z6) {
                                ?? obj5 = new Object();
                                obj5.N = true;
                                C8640xi0 c8640xi0 = new C8640xi0(f, c5651lk2, obj5);
                                C2436Xk2 d5 = c5651lk2.a.d();
                                C0669Gk2 c0669Gk2 = c5651lk2.c;
                                C6151nk2 c6151nk2 = new C6151nk2(c0669Gk2, c5651lk2.g, d5, c4654hl2);
                                c8640xi0.l(c6151nk2);
                                if (!C4904il2.a(c6151nk2.f, c0669Gk2.b) || !TX2.b(c6151nk2.g, c0669Gk2.a)) {
                                    c5651lk2.k.l(C0669Gk2.a(c0669Gk2, c6151nk2.g, c6151nk2.f, 4));
                                }
                                C0173Bq2 c0173Bq2 = c5651lk2.h;
                                if (c0173Bq2 != null) {
                                    c0173Bq2.f = true;
                                }
                                z4 = obj5.N;
                            }
                        }
                        return Boolean.valueOf(z4);
                    }
                }
                el = null;
                C4654hl2 c4654hl22 = c5651lk2.f;
                boolean z62 = c5651lk2.d;
                if (el == null) {
                }
                return Boolean.valueOf(z4);
        }
    }
}
