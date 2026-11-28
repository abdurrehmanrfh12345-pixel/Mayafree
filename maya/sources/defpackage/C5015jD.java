package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.Map;

/* renamed from: jD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5015jD extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ Resources T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5015jD(Context context, Resources resources, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = resources;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5015jD c5015jD = (C5015jD) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5015jD.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5015jD c5015jD = new C5015jD(this.S, this.T, cs);
        c5015jD.R = obj;
        return c5015jD;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Resources resources;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        LX2.c(obj);
        try {
            SharedPreferences sharedPreferences = this.S.getApplicationContext().getSharedPreferences("chess_ui", 0);
            C3419cq1 c3419cq1 = AbstractC5266kD.a;
            AbstractC5266kD.c.i(BU2.l(sharedPreferences.getInt("board_theme", 1), 0, AbstractC5266kD.b.size() - 1));
            AbstractC5266kD.d.i(BU2.l(sharedPreferences.getInt("piece_set", 1), 0, 1));
        } catch (Throwable unused) {
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inScaled = false;
            C4109fb[] c4109fbArr = new C4109fb[16];
            Iterator it = CP0.f(new C1727Qp1(new Integer(1), new C1727Qp1(new Integer(R.drawable.chess_w_pawn), new Integer(R.drawable.chess_b_pawn))), new C1727Qp1(new Integer(2), new C1727Qp1(new Integer(R.drawable.chess_w_knight), new Integer(R.drawable.chess_b_knight))), new C1727Qp1(new Integer(3), new C1727Qp1(new Integer(R.drawable.chess_w_bishop), new Integer(R.drawable.chess_b_bishop))), new C1727Qp1(new Integer(4), new C1727Qp1(new Integer(R.drawable.chess_w_rook), new Integer(R.drawable.chess_b_rook))), new C1727Qp1(new Integer(5), new C1727Qp1(new Integer(R.drawable.chess_w_queen), new Integer(R.drawable.chess_b_queen))), new C1727Qp1(new Integer(6), new C1727Qp1(new Integer(R.drawable.chess_w_king), new Integer(R.drawable.chess_b_king)))).entrySet().iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                resources = this.T;
                if (!hasNext) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                int intValue = ((Number) entry.getKey()).intValue();
                C1727Qp1 c1727Qp1 = (C1727Qp1) entry.getValue();
                c4109fbArr[intValue] = new C4109fb(BitmapFactory.decodeResource(resources, ((Number) c1727Qp1.N).intValue(), options));
                c4109fbArr[intValue | 8] = new C4109fb(BitmapFactory.decodeResource(resources, ((Number) c1727Qp1.O).intValue(), options));
            }
            C4109fb[] c4109fbArr2 = new C4109fb[16];
            for (Map.Entry entry2 : CP0.f(new C1727Qp1(new Integer(1), new C1727Qp1(new Integer(R.drawable.chess_f_w_pawn), new Integer(R.drawable.chess_f_b_pawn))), new C1727Qp1(new Integer(2), new C1727Qp1(new Integer(R.drawable.chess_f_w_knight), new Integer(R.drawable.chess_f_b_knight))), new C1727Qp1(new Integer(3), new C1727Qp1(new Integer(R.drawable.chess_f_w_bishop), new Integer(R.drawable.chess_f_b_bishop))), new C1727Qp1(new Integer(4), new C1727Qp1(new Integer(R.drawable.chess_f_w_rook), new Integer(R.drawable.chess_f_b_rook))), new C1727Qp1(new Integer(5), new C1727Qp1(new Integer(R.drawable.chess_f_w_queen), new Integer(R.drawable.chess_f_b_queen))), new C1727Qp1(new Integer(6), new C1727Qp1(new Integer(R.drawable.chess_f_w_king), new Integer(R.drawable.chess_f_b_king)))).entrySet()) {
                int intValue2 = ((Number) entry2.getKey()).intValue();
                C1727Qp1 c1727Qp12 = (C1727Qp1) entry2.getValue();
                c4109fbArr2[intValue2] = new C4109fb(BitmapFactory.decodeResource(resources, ((Number) c1727Qp12.N).intValue(), options));
                c4109fbArr2[intValue2 | 8] = new C4109fb(BitmapFactory.decodeResource(resources, ((Number) c1727Qp12.O).intValue(), options));
            }
            C3419cq1 c3419cq12 = AbstractC5266kD.a;
            AbstractC5266kD.a.setValue(new C4515hD(new C4109fb(BitmapFactory.decodeResource(resources, R.drawable.chess_board, options)), c4109fbArr, c4109fbArr2));
            rk1 = c0589Fq2;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) != null) {
            AbstractC5266kD.e.set(false);
        }
        return c0589Fq2;
    }
}
