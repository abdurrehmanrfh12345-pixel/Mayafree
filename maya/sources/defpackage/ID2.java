package defpackage;

import com.getmaya.android.data.wiki.WikiWorker;

/* loaded from: classes.dex */
public final class ID2 extends DS {
    public /* synthetic */ Object Q;
    public final /* synthetic */ WikiWorker R;
    public int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ID2(WikiWorker wikiWorker, CS cs) {
        super(cs);
        this.R = wikiWorker;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Q = obj;
        this.S |= Integer.MIN_VALUE;
        return this.R.f(this);
    }
}
