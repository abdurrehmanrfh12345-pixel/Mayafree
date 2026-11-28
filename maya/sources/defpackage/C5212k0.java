package defpackage;

import java.util.Collection;
import java.util.List;

/* renamed from: k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5212k0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Collection P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5212k0(int i, Collection collection) {
        super(1);
        this.O = i;
        this.P = collection;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return Boolean.valueOf(this.P.contains(obj));
            case 1:
                return Boolean.valueOf(this.P.contains(obj));
            default:
                return Boolean.valueOf(((List) obj).retainAll(this.P));
        }
    }
}
