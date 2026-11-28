package defpackage;

import android.content.Context;

/* renamed from: fC1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C4011fC1 implements InterfaceC1478Of0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C4011fC1(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC1478Of0
    public final Object apply(Object obj) {
        switch (this.a) {
            case 0:
                ((C4262gC1) this.b).c(EnumC6014nC1.O);
                return null;
            default:
                EC1 ec1 = EC1.e;
                ec1.d = (C0722Gy) obj;
                p13.a((Context) this.b);
                return ec1;
        }
    }
}
