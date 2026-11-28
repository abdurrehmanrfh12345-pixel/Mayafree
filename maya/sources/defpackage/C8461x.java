package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.Set;

/* renamed from: x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8461x extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8461x(TO to, AbstractC0324Dc1 abstractC0324Dc1) {
        super(0);
        this.O = 17;
        this.P = to;
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x011a, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x036d, code lost:
    
        if ((r4 - r2.a) < r6) goto L180;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC0439Ef0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        SharedPreferences sharedPreferences;
        boolean i;
        boolean z = true;
        z = true;
        z = true;
        CS cs = null;
        int i2 = 0;
        boolean z2 = false;
        i2 = 0;
        switch (this.O) {
            case 0:
                ((H) this.P).h0.a();
                return Boolean.TRUE;
            case 1:
                ((C6484p5) this.P).i();
                return C0589Fq2.a;
            case 2:
                C8487x6 c8487x6 = (C8487x6) this.P;
                c8487x6.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                long j = c8487x6.b;
                if (j <= 0) {
                    long j2 = c8487x6.e > 0 ? currentTimeMillis - c8487x6.e : -1L;
                    Set set = AbstractC1489Oi.a;
                    long j3 = currentTimeMillis - c8487x6.a;
                    boolean z3 = c8487x6.f;
                    boolean z4 = c8487x6.c;
                    if (j3 < 6000) {
                        return z3 ? Boolean.valueOf(z) : Boolean.valueOf(z);
                    }
                    z = false;
                }
                break;
            case 3:
                O7 o7 = (O7) this.P;
                InterfaceC0543Ff0 interfaceC0543Ff0 = o7.h;
                StringBuilder sb = new StringBuilder("AGENTIC llm slow no_first_byte_ms=");
                long j4 = o7.g;
                sb.append(j4);
                sb.append(" model=");
                sb.append(o7.b);
                interfaceC0543Ff0.l(sb.toString());
                return new H7(EnumC5044jK0.X, AbstractC1815Rl1.f(j4, "nothing from the model in ", " ms"), null, 0, null, null, 60);
            case 4:
                AbstractC5815mP0.b(((C1253Mb) this.P).P, null);
                return C0589Fq2.a;
            case 5:
                C2605Zb c2605Zb = (C2605Zb) this.P;
                c2605Zb.W.setValue(Boolean.valueOf(true ^ ((Boolean) c2605Zb.W.getValue()).booleanValue()));
                return C0589Fq2.a;
            case 6:
                AbstractC4044fK2.d((C2860ac) this.P);
                return C0589Fq2.a;
            case 7:
                ((C6366oc) this.P).b = null;
                return C0589Fq2.a;
            case 8:
                return (C9119zd) this.P;
            case 9:
                InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) this.P;
                if (interfaceC1974Sz0 != null && interfaceC1974Sz0.c()) {
                    i2 = 1;
                }
                return Boolean.valueOf(1 ^ i2);
            case 10:
                C5520lE c5520lE = C5520lE.a;
                C5520lE.b(Long.valueOf(((C5863mb0) this.P).a));
                return C0589Fq2.a;
            case 11:
                C5520lE c5520lE2 = C5520lE.a;
                C5520lE.i(new YE((C4029fH) this.P, cs, i2));
                return C0589Fq2.a;
            case 12:
                C5520lE c5520lE3 = C5520lE.a;
                C5520lE.i(new YE((C4280gH) this.P, cs, z ? 1 : 0));
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                return new C8043vK(((DH) this.P).b, null, null, null, null);
            case TYPE_ENUM_VALUE:
                ((C6040nJ) this.P).postInvalidateOnAnimation();
                return C0589Fq2.a;
            case 15:
                return ((Iterable) this.P).iterator();
            case 16:
                InterfaceC0439Ef0 interfaceC0439Ef0 = ((AL) this.P).v0;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                }
                return Boolean.TRUE;
            case TYPE_SINT32_VALUE:
                throw null;
            case TYPE_SINT64_VALUE:
                C3063bQ c3063bQ = (C3063bQ) this.P;
                Context context = c3063bQ.a;
                try {
                    try {
                        SharedPreferences create = EncryptedSharedPreferences.create(context, "maya_connectors_secure", new MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
                        c3063bQ.d(create);
                        return create;
                    } catch (Exception unused) {
                        context.deleteSharedPreferences("maya_connectors_secure");
                        try {
                            Context context2 = c3063bQ.a;
                            sharedPreferences = EncryptedSharedPreferences.create(context2, "maya_connectors_secure", new MasterKey.Builder(context2).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
                            c3063bQ.d(sharedPreferences);
                        } catch (Exception unused2) {
                            sharedPreferences = context.getSharedPreferences("maya_connectors_secure_fallback", 0);
                        }
                        return sharedPreferences;
                    }
                } catch (Throwable unused3) {
                    Context context22 = c3063bQ.a;
                    sharedPreferences = EncryptedSharedPreferences.create(context22, "maya_connectors_secure", new MasterKey.Builder(context22).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(), EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV, EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM);
                    c3063bQ.d(sharedPreferences);
                    return sharedPreferences;
                }
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((C7032rH0) this.P).d();
            case 20:
                return new C8400wk2((EnumC2135Un1) this.P, 0.0f);
            case 21:
                C5218k10 c5218k10 = (C5218k10) this.P;
                PW pw = (PW) c5218k10.b.getValue();
                if (pw != null) {
                    return Float.valueOf(pw.B(AbstractC8629xf1.a));
                }
                throw new IllegalArgumentException(("The density on DrawerState (" + c5218k10 + ") was not set. Did you use DrawerState with the ModalNavigationDrawer or DismissibleNavigationDrawer composables?").toString());
            case 22:
                C6458oz c6458oz = (C6458oz) this.P;
                c6458oz.getClass();
                c6458oz.d = new J70(SystemClock.elapsedRealtime());
                c6458oz.f = false;
                M92 m92 = c6458oz.h;
                C8707xz c8707xz = new C8707xz();
                m92.getClass();
                m92.j(null, c8707xz);
                return C0589Fq2.a;
            case 23:
                C2610Zc0 c2610Zc0 = (C2610Zc0) this.P;
                AbstractC0112Bb1 abstractC0112Bb1 = c2610Zc0.N;
                C2199Vd1 c2199Vd1 = null;
                while (true) {
                    C5501l90 c5501l90 = C5501l90.h0;
                    if (abstractC0112Bb1 == null) {
                        AbstractC0112Bb1 abstractC0112Bb12 = c2610Zc0.N;
                        if (!abstractC0112Bb12.Z) {
                            throw new IllegalStateException("visitChildren called on an unattached node".toString());
                        }
                        C2199Vd1 c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
                        AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12.S;
                        if (abstractC0112Bb13 == null) {
                            AbstractC4793iJ2.a(c2199Vd12, abstractC0112Bb12);
                        } else {
                            c2199Vd12.c(abstractC0112Bb13);
                        }
                        while (c2199Vd12.m()) {
                            AbstractC0112Bb1 abstractC0112Bb14 = (AbstractC0112Bb1) c2199Vd12.o(c2199Vd12.P - 1);
                            if ((abstractC0112Bb14.Q & 1024) == 0) {
                                AbstractC4793iJ2.a(c2199Vd12, abstractC0112Bb14);
                            } else {
                                while (true) {
                                    if (abstractC0112Bb14 == null) {
                                        break;
                                    }
                                    if ((abstractC0112Bb14.P & 1024) != 0) {
                                        C2199Vd1 c2199Vd13 = null;
                                        while (abstractC0112Bb14 != null) {
                                            if (abstractC0112Bb14 instanceof C1882Sc0) {
                                                C1882Sc0 c1882Sc0 = (C1882Sc0) abstractC0112Bb14;
                                                i = c1882Sc0.Q0().a ? NQ2.i(c1882Sc0) : AbstractC5321kQ2.e(c1882Sc0, 7, c5501l90);
                                            } else {
                                                if ((abstractC0112Bb14.P & 1024) != 0 && (abstractC0112Bb14 instanceof AbstractC9091zW)) {
                                                    int i3 = 0;
                                                    for (AbstractC0112Bb1 abstractC0112Bb15 = ((AbstractC9091zW) abstractC0112Bb14).b0; abstractC0112Bb15 != null; abstractC0112Bb15 = abstractC0112Bb15.S) {
                                                        if ((abstractC0112Bb15.P & 1024) != 0) {
                                                            i3++;
                                                            if (i3 == 1) {
                                                                abstractC0112Bb14 = abstractC0112Bb15;
                                                            } else {
                                                                if (c2199Vd13 == null) {
                                                                    c2199Vd13 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                                }
                                                                if (abstractC0112Bb14 != null) {
                                                                    c2199Vd13.c(abstractC0112Bb14);
                                                                    abstractC0112Bb14 = null;
                                                                }
                                                                c2199Vd13.c(abstractC0112Bb15);
                                                            }
                                                        }
                                                    }
                                                    if (i3 == 1) {
                                                    }
                                                }
                                                abstractC0112Bb14 = AbstractC4793iJ2.b(c2199Vd13);
                                            }
                                        }
                                    } else {
                                        abstractC0112Bb14 = abstractC0112Bb14.S;
                                    }
                                }
                            }
                        }
                    } else if (abstractC0112Bb1 instanceof C1882Sc0) {
                        C1882Sc0 c1882Sc02 = (C1882Sc0) abstractC0112Bb1;
                        i = c1882Sc02.Q0().a ? NQ2.i(c1882Sc02) : AbstractC5321kQ2.e(c1882Sc02, 7, c5501l90);
                    } else {
                        if ((abstractC0112Bb1.P & 1024) != 0 && (abstractC0112Bb1 instanceof AbstractC9091zW)) {
                            int i4 = 0;
                            for (AbstractC0112Bb1 abstractC0112Bb16 = ((AbstractC9091zW) abstractC0112Bb1).b0; abstractC0112Bb16 != null; abstractC0112Bb16 = abstractC0112Bb16.S) {
                                if ((abstractC0112Bb16.P & 1024) != 0) {
                                    i4++;
                                    if (i4 == 1) {
                                        abstractC0112Bb1 = abstractC0112Bb16;
                                    } else {
                                        if (c2199Vd1 == null) {
                                            c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                        }
                                        if (abstractC0112Bb1 != null) {
                                            c2199Vd1.c(abstractC0112Bb1);
                                            abstractC0112Bb1 = null;
                                        }
                                        c2199Vd1.c(abstractC0112Bb16);
                                    }
                                }
                            }
                            if (i4 == 1) {
                            }
                        }
                        abstractC0112Bb1 = AbstractC4793iJ2.b(c2199Vd1);
                    }
                }
                z2 = i;
                return Boolean.valueOf(z2);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C0539Fe0 c0539Fe0 = (C0539Fe0) this.P;
                C0435Ee0 c0435Ee0 = (c0539Fe0.O == null || !c0539Fe0.Q) ? new C0435Ee0(c0539Fe0.N, c0539Fe0.O, new C0123Be0(0), c0539Fe0.P, c0539Fe0.R) : new C0435Ee0(c0539Fe0.N, new File(c0539Fe0.N.getNoBackupFilesDir(), c0539Fe0.O).getAbsolutePath(), new C0123Be0(0), c0539Fe0.P, c0539Fe0.R);
                c0435Ee0.setWriteAheadLoggingEnabled(c0539Fe0.T);
                return c0435Ee0;
            case 25:
                ((AbstractTextureViewSurfaceTextureListenerC3378cg0) this.P).getClass();
                return C0589Fq2.a;
            case 26:
                return ((Context) ((C6510pB1) this.P).O).getSharedPreferences("gf_spine", 0);
            case 27:
                return java.util.Base64.getEncoder().encodeToString(((C9184zt0) this.P).a);
            case 28:
                return ((C1438Nv0) this.P).a.getSharedPreferences("image_relay_talk", 0);
            default:
                return (InputMethodManager) ((View) ((C4526hF2) this.P).O).getContext().getSystemService("input_method");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8461x(Object obj, int i) {
        super(0);
        this.O = i;
        this.P = obj;
    }
}
