package defpackage;

import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: uZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7853uZ extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public InterfaceC3872ee1 R;
    public C8103vZ S;
    public File T;
    public String U;
    public String V;
    public int W;
    public final /* synthetic */ C8103vZ X;
    public final /* synthetic */ File Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ String a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7853uZ(C8103vZ c8103vZ, File file, String str, String str2, CS cs) {
        super(1, cs);
        this.X = c8103vZ;
        this.Y = file;
        this.Z = str;
        this.a0 = str2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str = this.Z;
        String str2 = this.a0;
        return new C7853uZ(this.X, this.Y, str, str2, (CS) obj).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C8103vZ c8103vZ;
        File file;
        String str;
        InterfaceC3872ee1 interfaceC3872ee1;
        String str2;
        InterfaceC3872ee1 interfaceC3872ee12;
        C8103vZ c8103vZ2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.W;
        try {
            if (i == 0) {
                LX2.c(obj);
                C6534pH1 c6534pH1 = C8103vZ.f;
                c8103vZ = this.X;
                c8103vZ.getClass();
                ConcurrentHashMap concurrentHashMap = C8103vZ.h;
                file = this.Y;
                InterfaceC3872ee1 interfaceC3872ee13 = (InterfaceC3872ee1) concurrentHashMap.computeIfAbsent(file.getAbsolutePath(), new Object());
                this.R = interfaceC3872ee13;
                this.S = c8103vZ;
                this.T = file;
                String str3 = this.Z;
                this.U = str3;
                String str4 = this.a0;
                this.V = str4;
                this.W = 1;
                if (((C4625he1) interfaceC3872ee13).d(this, null) == enumC7579tT) {
                    return enumC7579tT;
                }
                str = str3;
                interfaceC3872ee1 = interfaceC3872ee13;
                str2 = str4;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c8103vZ2 = this.S;
                    interfaceC3872ee12 = this.R;
                    try {
                        LX2.c(obj);
                        C6534pH1 c6534pH12 = C8103vZ.f;
                        c8103vZ2.getClass();
                        JSONObject g = C8103vZ.g((AbstractC6104nZ) obj);
                        ((C4625he1) interfaceC3872ee12).f(null);
                        return g;
                    } catch (Throwable th) {
                        th = th;
                        ((C4625he1) interfaceC3872ee12).f(null);
                        throw th;
                    }
                }
                str2 = this.V;
                str = this.U;
                file = this.T;
                C8103vZ c8103vZ3 = this.S;
                interfaceC3872ee1 = this.R;
                LX2.c(obj);
                c8103vZ = c8103vZ3;
            }
            this.R = interfaceC3872ee1;
            this.S = c8103vZ;
            this.T = null;
            this.U = null;
            this.V = null;
            this.W = 2;
            Object e = C8103vZ.e(c8103vZ, file, str, str2, this);
            if (e == enumC7579tT) {
                return enumC7579tT;
            }
            c8103vZ2 = c8103vZ;
            obj = e;
            interfaceC3872ee12 = interfaceC3872ee1;
            C6534pH1 c6534pH122 = C8103vZ.f;
            c8103vZ2.getClass();
            JSONObject g2 = C8103vZ.g((AbstractC6104nZ) obj);
            ((C4625he1) interfaceC3872ee12).f(null);
            return g2;
        } catch (Throwable th2) {
            th = th2;
            interfaceC3872ee12 = interfaceC3872ee1;
            ((C4625he1) interfaceC3872ee12).f(null);
            throw th;
        }
    }
}
