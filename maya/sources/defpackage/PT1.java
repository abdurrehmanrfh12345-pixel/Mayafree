package defpackage;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import com.getmaya.android.R;
import com.getmaya.android.relay.SendToPcActivity;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class PT1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public Iterator S;
    public int T;
    public final /* synthetic */ List U;
    public final /* synthetic */ C1631Pr1 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ SendToPcActivity X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PT1(List list, C1631Pr1 c1631Pr1, Context context, SendToPcActivity sendToPcActivity, CS cs) {
        super(2, cs);
        this.U = list;
        this.V = c1631Pr1;
        this.W = context;
        this.X = sendToPcActivity;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((PT1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new PT1(this.U, this.V, this.W, this.X, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0068 -> B:6:0x0018). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006d -> B:8:0x0032). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Iterator it;
        int i;
        Iterator it2;
        C3673dr1 c3673dr1;
        boolean hasNext;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.T;
        C1631Pr1 c1631Pr1 = this.V;
        List list = this.U;
        if (i2 == 0) {
            LX2.c(obj);
            it = list.iterator();
            i = 0;
            hasNext = it.hasNext();
            SendToPcActivity sendToPcActivity = this.X;
            if (!hasNext) {
            }
        } else if (i2 == 1) {
            i = this.R;
            it2 = this.S;
            LX2.c(obj);
            c3673dr1 = (C3673dr1) obj;
            if (c3673dr1 == null) {
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.R;
            it2 = this.S;
            LX2.c(obj);
            it = it2;
            i++;
            hasNext = it.hasNext();
            SendToPcActivity sendToPcActivity2 = this.X;
            if (!hasNext) {
                Uri uri = (Uri) it.next();
                LV lv = AbstractC7349sY.b;
                OT1 ot1 = new OT1(sendToPcActivity2, c1631Pr1, uri, null);
                this.S = it;
                this.R = i;
                this.T = 1;
                Object h = KX2.h(lv, ot1, this);
                if (h == enumC7579tT) {
                    return enumC7579tT;
                }
                it2 = it;
                obj = h;
                c3673dr1 = (C3673dr1) obj;
                if (c3673dr1 == null) {
                    this.S = it2;
                    this.R = i;
                    this.T = 2;
                    if (c1631Pr1.C(c3673dr1, "", this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    it = it2;
                    i++;
                    hasNext = it.hasNext();
                    SendToPcActivity sendToPcActivity22 = this.X;
                    if (!hasNext) {
                        File file = W5.a;
                        W5.c("PCFILE share sent=" + i + " of " + list.size());
                        Context context = this.W;
                        Toast.makeText(context, i > 0 ? AbstractC8320wQ2.h(context, R.string.system_pcwork_share_sending, String.valueOf(i)) : AbstractC8320wQ2.h(context, R.string.system_pcwork_share_unreadable, new Object[0]), 1).show();
                        sendToPcActivity22.finish();
                        return C0589Fq2.a;
                    }
                } else {
                    it = it2;
                    hasNext = it.hasNext();
                    SendToPcActivity sendToPcActivity222 = this.X;
                    if (!hasNext) {
                    }
                }
            }
        }
    }
}
