package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: zX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9096zX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C1476Oe2 R;
    public C4536hI0 S;
    public int T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ MayaForegroundService W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9096zX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.W = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9096zX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C9096zX0 c9096zX0 = new C9096zX0(this.W, cs);
        c9096zX0.V = obj;
        return c9096zX0;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00b8 A[Catch: Exception -> 0x00c9, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x00c9, blocks: (B:10:0x00b8, B:63:0x0075), top: B:62:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d5 A[Catch: Exception -> 0x00e9, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x00e9, blocks: (B:15:0x00d5, B:60:0x0066), top: B:59:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00ed A[Catch: Exception -> 0x012b, TRY_ENTER, TryCatch #0 {Exception -> 0x012b, blocks: (B:22:0x00ed, B:25:0x00ff, B:27:0x0109, B:55:0x0048, B:57:0x0057), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0109 A[Catch: Exception -> 0x012b, TRY_LEAVE, TryCatch #0 {Exception -> 0x012b, blocks: (B:22:0x00ed, B:25:0x00ff, B:27:0x0109, B:55:0x0048, B:57:0x0057), top: B:2:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0148 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0166 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x017a -> B:8:0x00b2). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        C1476Oe2 c1476Oe2;
        C4536hI0 c4536hI0;
        C2360Wr2 q;
        C5888mh1 o;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        switch (i) {
            case 0:
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.V;
                C2566Yr0 c2566Yr0 = C1476Oe2.S;
                Context applicationContext = this.W.getApplicationContext();
                c1476Oe2 = C1476Oe2.T;
                if (c1476Oe2 == null) {
                    synchronized (c2566Yr0) {
                        c1476Oe2 = C1476Oe2.T;
                        if (c1476Oe2 == null) {
                            c1476Oe2 = new C1476Oe2(applicationContext.getApplicationContext());
                            C1476Oe2.T = c1476Oe2;
                        }
                    }
                }
                interfaceC7329sT = interfaceC7329sT2;
                c4536hI0 = C4536hI0.w.r(this.W.getApplicationContext());
                i = 0;
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                    this.V = interfaceC7329sT;
                    this.R = c1476Oe2;
                    this.S = c4536hI0;
                    this.T = i;
                    this.U = 1;
                    if (c1476Oe2.A(this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (System.currentTimeMillis() >= this.W.c1) {
                        MayaForegroundService mayaForegroundService = this.W;
                        this.V = interfaceC7329sT;
                        this.R = c1476Oe2;
                        this.S = c4536hI0;
                        this.T = i;
                        this.U = 2;
                        if (MayaForegroundService.j1(mayaForegroundService, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    if (i % 15 == 0) {
                        this.V = interfaceC7329sT;
                        this.R = c1476Oe2;
                        this.S = c4536hI0;
                        this.T = i;
                        this.U = 3;
                        if (c4536hI0.o(this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        if (c4536hI0.g.getValue() == EnumC4787iI0.S) {
                            this.W.i2 = true;
                            RV rv = AbstractC7349sY.a;
                            C2646Zl0 c2646Zl0 = AbstractC5315kP0.a;
                            C8846yX0 c8846yX0 = new C8846yX0(this.W, null);
                            this.V = interfaceC7329sT;
                            this.R = c1476Oe2;
                            this.S = c4536hI0;
                            this.T = i;
                            this.U = 4;
                            if (KX2.h(c2646Zl0, c8846yX0, this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                        o = C5888mh1.k.o(this.W.getApplicationContext());
                        this.V = interfaceC7329sT;
                        this.R = c1476Oe2;
                        this.S = c4536hI0;
                        this.T = i;
                        this.U = 5;
                        if (o.b(false, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        q = C2360Wr2.m.q(this.W.getApplicationContext());
                        this.V = interfaceC7329sT;
                        this.R = c1476Oe2;
                        this.S = c4536hI0;
                        this.T = i;
                        this.U = 6;
                        if (q.d(false, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    i++;
                    this.V = interfaceC7329sT;
                    this.R = c1476Oe2;
                    this.S = c4536hI0;
                    this.T = i;
                    this.U = 7;
                    if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (AbstractC5815mP0.d(interfaceC7329sT)) {
                        return C0589Fq2.a;
                    }
                }
            case 1:
                i = this.T;
                c4536hI0 = this.S;
                c1476Oe2 = this.R;
                interfaceC7329sT = (InterfaceC7329sT) this.V;
                try {
                    LX2.c(obj);
                } catch (Exception unused) {
                }
                if (System.currentTimeMillis() >= this.W.c1) {
                }
                if (i % 15 == 0) {
                }
                i++;
                this.V = interfaceC7329sT;
                this.R = c1476Oe2;
                this.S = c4536hI0;
                this.T = i;
                this.U = 7;
                if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            case 2:
                i = this.T;
                c4536hI0 = this.S;
                c1476Oe2 = this.R;
                interfaceC7329sT = (InterfaceC7329sT) this.V;
                try {
                    LX2.c(obj);
                } catch (Exception unused2) {
                }
                if (i % 15 == 0) {
                }
                i++;
                this.V = interfaceC7329sT;
                this.R = c1476Oe2;
                this.S = c4536hI0;
                this.T = i;
                this.U = 7;
                if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            case 3:
                i = this.T;
                c4536hI0 = this.S;
                c1476Oe2 = this.R;
                interfaceC7329sT = (InterfaceC7329sT) this.V;
                LX2.c(obj);
                if (c4536hI0.g.getValue() == EnumC4787iI0.S) {
                }
                o = C5888mh1.k.o(this.W.getApplicationContext());
                this.V = interfaceC7329sT;
                this.R = c1476Oe2;
                this.S = c4536hI0;
                this.T = i;
                this.U = 5;
                if (o.b(false, this) == enumC7579tT) {
                }
                q = C2360Wr2.m.q(this.W.getApplicationContext());
                this.V = interfaceC7329sT;
                this.R = c1476Oe2;
                this.S = c4536hI0;
                this.T = i;
                this.U = 6;
                if (q.d(false, this) == enumC7579tT) {
                }
                i++;
                this.V = interfaceC7329sT;
                this.R = c1476Oe2;
                this.S = c4536hI0;
                this.T = i;
                this.U = 7;
                if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            case 4:
                i = this.T;
                c4536hI0 = this.S;
                c1476Oe2 = this.R;
                interfaceC7329sT = (InterfaceC7329sT) this.V;
                LX2.c(obj);
                o = C5888mh1.k.o(this.W.getApplicationContext());
                this.V = interfaceC7329sT;
                this.R = c1476Oe2;
                this.S = c4536hI0;
                this.T = i;
                this.U = 5;
                if (o.b(false, this) == enumC7579tT) {
                }
                q = C2360Wr2.m.q(this.W.getApplicationContext());
                this.V = interfaceC7329sT;
                this.R = c1476Oe2;
                this.S = c4536hI0;
                this.T = i;
                this.U = 6;
                if (q.d(false, this) == enumC7579tT) {
                }
                i++;
                this.V = interfaceC7329sT;
                this.R = c1476Oe2;
                this.S = c4536hI0;
                this.T = i;
                this.U = 7;
                if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            case 5:
                i = this.T;
                c4536hI0 = this.S;
                c1476Oe2 = this.R;
                interfaceC7329sT = (InterfaceC7329sT) this.V;
                try {
                    LX2.c(obj);
                } catch (Exception unused3) {
                }
                q = C2360Wr2.m.q(this.W.getApplicationContext());
                this.V = interfaceC7329sT;
                this.R = c1476Oe2;
                this.S = c4536hI0;
                this.T = i;
                this.U = 6;
                if (q.d(false, this) == enumC7579tT) {
                }
                i++;
                this.V = interfaceC7329sT;
                this.R = c1476Oe2;
                this.S = c4536hI0;
                this.T = i;
                this.U = 7;
                if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            case 6:
                i = this.T;
                c4536hI0 = this.S;
                c1476Oe2 = this.R;
                interfaceC7329sT = (InterfaceC7329sT) this.V;
                try {
                    LX2.c(obj);
                } catch (Exception unused4) {
                }
                i++;
                this.V = interfaceC7329sT;
                this.R = c1476Oe2;
                this.S = c4536hI0;
                this.T = i;
                this.U = 7;
                if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            case 7:
                i = this.T;
                c4536hI0 = this.S;
                c1476Oe2 = this.R;
                interfaceC7329sT = (InterfaceC7329sT) this.V;
                LX2.c(obj);
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
