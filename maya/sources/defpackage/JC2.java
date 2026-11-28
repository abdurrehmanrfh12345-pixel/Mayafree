package defpackage;

import android.graphics.Rect;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class JC2 extends DS {
    public Object Q;
    public MayaAccessibilityService R;
    public Object S;
    public Object T;
    public Object U;
    public Object V;
    public Rect W;
    public Iterator X;
    public boolean Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ LC2 a0;
    public int b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JC2(LC2 lc2, CS cs) {
        super(cs);
        this.a0 = lc2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.Z = obj;
        this.b0 |= Integer.MIN_VALUE;
        return this.a0.j(null, null, false, this);
    }
}
