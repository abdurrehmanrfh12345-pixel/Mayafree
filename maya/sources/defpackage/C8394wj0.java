package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: wj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8394wj0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC5025jF1 R;
    public C2928at S;
    public int T;
    public final /* synthetic */ InterfaceC5262kC U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8394wj0(C4181ft c4181ft, CS cs) {
        super(2, cs);
        this.U = c4181ft;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8394wj0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8394wj0((C4181ft) this.U, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0032 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003b A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:7:0x0033, B:9:0x003b, B:10:0x0049, B:17:0x0060, B:19:0x0026, B:23:0x0063, B:26:0x0067, B:27:0x0068, B:34:0x0021, B:12:0x004a, B:14:0x0056), top: B:2:0x0006, inners: #2 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0030 -> B:7:0x0033). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC5025jF1 interfaceC5025jF1;
        C2928at it;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                interfaceC5025jF1 = this.U;
                it = interfaceC5025jF1.iterator();
                this.R = interfaceC5025jF1;
                this.S = it;
                this.T = 1;
                obj = it.b(this);
                if (obj == enumC7579tT) {
                }
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = this.S;
                interfaceC5025jF1 = this.R;
                LX2.c(obj);
                if (((Boolean) obj).booleanValue()) {
                    boolean z = false;
                    AbstractC8644xj0.b.set(false);
                    synchronized (AbstractC2731a52.b) {
                        C1056Kd1 c1056Kd1 = ((C8144vj0) AbstractC2731a52.i.get()).h;
                        if (c1056Kd1 != null && c1056Kd1.h()) {
                            z = true;
                        }
                    }
                    if (z) {
                        AbstractC2731a52.a();
                    }
                    this.R = interfaceC5025jF1;
                    this.S = it;
                    this.T = 1;
                    obj = it.b(this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        interfaceC5025jF1.g(null);
                        return C0589Fq2.a;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CancellationException cancellationException = th instanceof CancellationException ? th : null;
                if (cancellationException == null) {
                    cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                    cancellationException.initCause(th);
                }
                interfaceC5025jF1.g(cancellationException);
                throw th2;
            }
        }
    }
}
