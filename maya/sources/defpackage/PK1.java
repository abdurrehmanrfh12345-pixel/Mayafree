package defpackage;

/* loaded from: classes2.dex */
public abstract class PK1 extends AbstractC8163vo {
    public PK1(CS cs) {
        super(cs);
        if (cs != null && cs.h() != F30.N) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
        }
    }

    @Override // defpackage.CS
    public final InterfaceC5580lT h() {
        return F30.N;
    }
}
