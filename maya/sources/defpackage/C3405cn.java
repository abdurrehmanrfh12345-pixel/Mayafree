package defpackage;

import android.content.Context;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: cn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3405cn extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3405cn(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3405cn) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3405cn(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        q13 q13Var = C4526hF2.U;
        Context context = this.R;
        ArrayList i = q13Var.z(context).i();
        if (i.isEmpty()) {
            return new C5417ko2(null, 0, "Nothing labelled yet — use the 👍/👎 buttons on the decision log first.");
        }
        try {
            File file = new File(context.getExternalFilesDir(null), "msa_corpus");
            file.mkdirs();
            File file2 = new File(file, "msa_labels.jsonl");
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file2), GC.a), 8192);
            try {
                Iterator it = i.iterator();
                while (it.hasNext()) {
                    C7337sV c7337sV = (C7337sV) it.next();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ts", c7337sV.b);
                    jSONObject.put("label", c7337sV.r == AT.SHOULD_HAVE_RESPONDED ? 1 : 0);
                    jSONObject.put("action", c7337sV.d.name());
                    jSONObject.put("p_direct", c7337sV.e);
                    jSONObject.put("alpha", c7337sV.f);
                    jSONObject.put("p_final", c7337sV.g);
                    jSONObject.put("tau_high", c7337sV.h);
                    jSONObject.put("engagement", c7337sV.i);
                    jSONObject.put("regime", c7337sV.c);
                    jSONObject.put("name_score", c7337sV.k);
                    jSONObject.put("is_owner", c7337sV.j);
                    jSONObject.put("duration_ms", c7337sV.l);
                    jSONObject.put("hard_open", c7337sV.m);
                    jSONObject.put("scorer", c7337sV.o);
                    bufferedWriter.append((CharSequence) jSONObject.toString()).append('\n');
                }
                PZ2.s(bufferedWriter, null);
                i.size();
                file2.getAbsolutePath();
                return new C5417ko2(file2, i.size(), null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(bufferedWriter, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            String message = th3.getMessage();
            if (message == null) {
                message = "Export failed";
            }
            return new C5417ko2(null, 0, message);
        }
    }
}
