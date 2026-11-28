package defpackage;

/* renamed from: gW, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC4340gW implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ AbstractC4842iW O;

    public /* synthetic */ RunnableC4340gW(AbstractC4842iW abstractC4842iW, int i) {
        this.N = i;
        this.O = abstractC4842iW;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                AbstractC4842iW abstractC4842iW = this.O;
                abstractC4842iW.getClass();
                try {
                    abstractC4842iW.e.get();
                    AbstractC4842iW.m.decrementAndGet();
                    AbstractC4842iW.l.get();
                    abstractC4842iW.toString();
                    return;
                } catch (Exception e) {
                    abstractC4842iW.toString();
                    synchronized (abstractC4842iW.a) {
                        throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", abstractC4842iW, Boolean.valueOf(abstractC4842iW.c), Integer.valueOf(abstractC4842iW.b)), e);
                    }
                }
            case 1:
                this.O.a();
                return;
            default:
                this.O.b();
                return;
        }
    }

    public /* synthetic */ RunnableC4340gW(AbstractC4842iW abstractC4842iW, String str) {
        this.N = 0;
        this.O = abstractC4842iW;
    }
}
