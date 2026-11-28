package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class LF0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC4055fN1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LF0(InterfaceC4055fN1 interfaceC4055fN1, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC4055fN1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                InterfaceC4055fN1 interfaceC4055fN1 = this.P;
                return Boolean.valueOf(interfaceC4055fN1 != null ? interfaceC4055fN1.b(obj) : true);
            default:
                return new NF0(this.P, (Map) obj);
        }
    }
}
