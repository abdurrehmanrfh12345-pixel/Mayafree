package defpackage;

import android.content.Context;
import android.os.Build;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.telemetry.OpsUploader;
import java.util.List;
import java.util.Objects;

/* renamed from: nn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6162nn1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Context R;
    public C4911in1 S;
    public List T;
    public int U;
    public final /* synthetic */ OpsUploader V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6162nn1(OpsUploader opsUploader, CS cs) {
        super(2, cs);
        this.V = opsUploader;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6162nn1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6162nn1(this.V, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00aa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x009b -> B:5:0x009e). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Context context;
        C4911in1 c4911in1;
        List list;
        EnumC5161jn1 enumC5161jn1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = this.T;
            c4911in1 = this.S;
            context = this.R;
            LX2.c(obj);
            enumC5161jn1 = (EnumC5161jn1) obj;
            list.size();
            Objects.toString(enumC5161jn1);
            if (enumC5161jn1 == EnumC5161jn1.N) {
                if (enumC5161jn1 != EnumC5161jn1.O) {
                    if (list.size() <= 1) {
                        String str = (String) SK.M(list);
                        if (str != null) {
                            AbstractC1564Pa2.p0(120, str);
                        }
                        c4911in1.j(1);
                    } else {
                        list = list.subList(0, list.size() / 2);
                        C3160bo0 c3160bo0 = OpsUploader.U;
                        this.R = context;
                        this.S = c4911in1;
                        this.T = list;
                        this.U = 1;
                        obj = c3160bo0.B(context, list, this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        enumC5161jn1 = (EnumC5161jn1) obj;
                        list.size();
                        Objects.toString(enumC5161jn1);
                        if (enumC5161jn1 == EnumC5161jn1.N) {
                            c4911in1.j(list.size());
                        }
                    }
                }
            }
            return CJ0.a();
        }
        LX2.c(obj);
        Context context2 = this.V.N;
        C3160bo0 c3160bo02 = OpsUploader.U;
        if (!C3160bo0.j(context2)) {
            YO2.g("V+VWCrcycZx+px+0KJfraVrjQxOoaTzAP7gC9imM4A==");
            return CJ0.a();
        }
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                BP2.f(context2);
            } catch (Throwable unused) {
            }
        }
        if (CP.T.k(context2).q()) {
            try {
                PP2.c(context2);
            } catch (Throwable unused2) {
            }
        }
        ME1 me1 = MayaForegroundService.E5;
        if (me1.N.getValue() != EnumC5732m41.N) {
            Objects.toString(me1.N.getValue());
            return CJ0.a();
        }
        C4911in1 f = C4911in1.g.f(context2);
        if (f.n()) {
            return CJ0.a();
        }
        List q = C4911in1.q(f);
        if (q.isEmpty()) {
            return CJ0.a();
        }
        context = context2;
        c4911in1 = f;
        list = q;
        C3160bo0 c3160bo03 = OpsUploader.U;
        this.R = context;
        this.S = c4911in1;
        this.T = list;
        this.U = 1;
        obj = c3160bo03.B(context, list, this);
        if (obj == enumC7579tT) {
        }
        enumC5161jn1 = (EnumC5161jn1) obj;
        list.size();
        Objects.toString(enumC5161jn1);
        if (enumC5161jn1 == EnumC5161jn1.N) {
        }
        return CJ0.a();
    }
}
