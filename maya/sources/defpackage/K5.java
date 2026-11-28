package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class K5 extends DS {
    public Object Q;
    public String R;
    public MayaAccessibilityService S;
    public String T;
    public JSONObject U;
    public int V;
    public long W;
    public /* synthetic */ Object X;
    public final /* synthetic */ S5 Y;
    public int Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K5(S5 s5, CS cs) {
        super(cs);
        this.Y = s5;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.q(null, this);
    }
}
