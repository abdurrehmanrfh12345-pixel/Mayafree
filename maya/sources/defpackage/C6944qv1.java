package defpackage;

import android.content.Context;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Iterator;

/* renamed from: qv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6944qv1 extends DS {
    public Object Q;
    public Context R;
    public MayaAccessibilityService S;
    public Iterator T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C7443sv1 W;
    public int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6944qv1(C7443sv1 c7443sv1, CS cs) {
        super(cs);
        this.W = c7443sv1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.V = obj;
        this.X |= Integer.MIN_VALUE;
        return this.W.c(null, this);
    }
}
