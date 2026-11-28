package defpackage;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class TP extends DS {
    public WP Q;
    public YP R;
    public String S;
    public JSONObject T;
    public Map U;
    public long V;
    public /* synthetic */ Object W;
    public final /* synthetic */ WP X;
    public int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TP(WP wp, CS cs) {
        super(cs);
        this.X = wp;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        this.W = obj;
        this.Y |= Integer.MIN_VALUE;
        Object g = this.X.g(null, null, null, null, this);
        return g == EnumC7579tT.N ? g : new SK1(g);
    }
}
