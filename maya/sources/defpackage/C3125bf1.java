package defpackage;

import android.os.Bundle;

/* renamed from: bf1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3125bf1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Bundle P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3125bf1(int i, Bundle bundle) {
        super(1);
        this.O = i;
        this.P = bundle;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return Boolean.valueOf(!this.P.containsKey((String) obj));
            default:
                return Boolean.valueOf(!this.P.containsKey((String) obj));
        }
    }
}
