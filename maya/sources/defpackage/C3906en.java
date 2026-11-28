package defpackage;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* renamed from: en, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3906en extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3906en(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3906en) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3906en(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List<C7337sV> l0;
        LX2.c(obj);
        q13 q13Var = C4526hF2.U;
        Context context = this.R;
        C4526hF2 z = q13Var.z(context);
        synchronized (z.P) {
            l0 = SK.l0(new XK1(z.G()), 200);
        }
        if (l0.isEmpty()) {
            return new C5417ko2(null, 0, "No decisions recorded yet.");
        }
        try {
            File file = new File(context.getExternalFilesDir(null), "msa_corpus");
            file.mkdirs();
            File file2 = new File(file, "msa_decisions.csv");
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2), GC.a), 8192);
            try {
                bufferedWriter.append((CharSequence) "time,action,p_direct,alpha,p_final,tau_high,engagement,regime,name_score,is_owner,hard_open,duration_ms,gist,scorer,reason").append('\n');
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss", Locale.US);
                for (C7337sV c7337sV : l0) {
                    bufferedWriter.append((CharSequence) SK.R(TK.m(simpleDateFormat.format(new Date(c7337sV.b)), c7337sV.d.name(), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.e)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.f)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.g)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.h)}, 1)), String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.i)}, 1)), c7337sV.c, String.format("%.4f", Arrays.copyOf(new Object[]{Float.valueOf(c7337sV.k)}, 1)), String.valueOf(c7337sV.j), String.valueOf(c7337sV.m), String.valueOf(c7337sV.l), String.valueOf(c7337sV.n), c7337sV.o, "\"" + AbstractC2396Xa2.s(c7337sV.p, "\"", "\"\"", false) + "\""), ",", null, null, null, 62)).append('\n');
                }
                PZ2.s(bufferedWriter, null);
                return new C5417ko2(file2, l0.size(), null);
            } finally {
            }
        } catch (Throwable th) {
            String message = th.getMessage();
            if (message == null) {
                message = "Dump failed";
            }
            return new C5417ko2(null, 0, message);
        }
    }
}
