package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class GP {
    public static final List a;

    static {
        YP yp = new YP("gdrive", "Google Drive", HP.FILES, 1, "Files you create or pick", TK.m("Save notes, reports and documents straight to your Drive", "Read back any file you picked or she created", "Make folders and organise what she put there", "Get a shareable link for a file", "Move a file to the trash (recoverable from Drive)"), "Maya sees ONLY the files she creates and the ones you hand her in Google's own picker. The rest of your Drive stays invisible to her — Google's file-by-file permission, not a promise we make.", new C2215Vh1("994106688046-mc0kjd0u5no7kl1sndvam504a0uhalur.apps.googleusercontent.com", "https://accounts.google.com/o/oauth2/v2/auth", "https://oauth2.googleapis.com/token", null, Collections.singletonList("https://www.googleapis.com/auth/drive.file"), CP0.f(new C1727Qp1("access_type", "offline"), new C1727Qp1("prompt", "consent"), new C1727Qp1("trigger_onepick", "true")), AbstractC2396Xa2.m("994106688046-mc0kjd0u5no7kl1sndvam504a0uhalur.apps.googleusercontent.com", ".apps.googleusercontent.com", false) ? AbstractC1815Rl1.g("com.googleusercontent.apps.", AbstractC1564Pa2.Z("994106688046-mc0kjd0u5no7kl1sndvam504a0uhalur.apps.googleusercontent.com", ".apps.googleusercontent.com"), ":/oauth2redirect") : "com.getmaya.android.oauth:/callback", 40), null, null, "Full Drive access (searching every file) needs Google's restricted scopes, which cost a paid annual security assessment. This connector deliberately stays on the free, narrow one.", 1792);
        HP hp = HP.CODE;
        YP yp2 = new YP("github", "GitHub", hp, 2, "Repos, issues and files", TK.m("List your repositories and read any file in them", "Create or update a file and commit it", "Read, open and comment on issues", "Search code across your repos"), "Maya can read and write the repositories you grant. She never touches repos outside that grant.", new C2215Vh1("Ov23liMEwGagdRooMfSH", "https://github.com/login/oauth/authorize", "https://github.com/login/oauth/access_token", "https://github.com/login/device/code", TK.m("repo", "read:user"), null, null, 224), "https://github.com/settings/personal-access-tokens/new", TK.m("Open github.com → Settings → Developer settings → Personal access tokens → Fine-grained tokens.", "Generate a token, pick the repositories Maya should reach.", "Give it Repository permissions: Contents = Read and write, Issues = Read and write, Metadata = Read.", "Copy the token (it is shown once) and paste it below."), null, 3072);
        YP yp3 = new YP("vercel", "Vercel", hp, 3, "Put a site online", TK.m("Deploy a website Maya built and give you the live URL", "Read the build log when a deploy fails", "List your projects and their latest deployments"), "A Vercel token can reach every project on your account. Maya only deploys and reads deployments - she never deletes a project.", null, "https://vercel.com/account/tokens", TK.m("Open vercel.com and sign in (a free Hobby account is enough).", "Go to Settings -> Tokens, or open vercel.com/account/tokens.", "Create a token. Scope it to your account, and give it no expiry unless you want to repaste it.", "Copy the token and paste it below."), "The free Hobby plan deploys fine. It is for personal projects only - commercial sites need a paid plan, which is Vercel's rule, not Maya's.", 1152);
        HP hp2 = HP.NOTES;
        a = TK.m(yp, yp2, yp3, new YP("notion", "Notion", hp2, 3, "Pages, notes and databases", TK.m("Search your shared pages and read them", "Create a new page", "Append notes to an existing page"), "Maya sees only the pages you explicitly share with the integration in Notion — nothing else in the workspace.", null, "https://www.notion.so/my-integrations", TK.m("Open notion.so/my-integrations and create a new internal integration.", "Copy its Internal Integration Secret and paste it below.", "In Notion, open each page you want Maya to reach → ••• → Connections → add your integration."), null, 3200), new YP("telegram", "Telegram", HP.COMMS, 3, "Send yourself messages and files", TK.m("Send a message to your saved chat", "Send a file or a photo", "Push an alert when a long task finishes"), "A bot you own, talking only to the chat you point it at. It cannot read your other Telegram conversations.", null, "https://t.me/BotFather", TK.m("Open Telegram and message @BotFather → /newbot, then follow the prompts.", "Copy the bot token BotFather gives you and paste it below.", "Send your new bot any message, then tap Detect chat so Maya knows where to reply."), null, 3200), new YP("todoist", "Todoist", hp2, 3, "Your real task list", TK.m("Add a task, with a due date in plain language", "List what's due today or overdue", "Tick a task off"), "Your personal API token — full access to your own Todoist, and nothing outside it.", null, "https://app.todoist.com/app/settings/integrations/developer", TK.m("Open Todoist → Settings → Integrations → Developer.", "Copy the API token shown there and paste it below."), null, 3200), new YP("gitlab", "GitLab", hp, 3, "Projects, issues and files", TK.m("List your projects and read files in them", "Create or update a file and commit it", "Read and open issues"), "A personal access token you scope yourself — give it the api scope for write access, or read_api to keep Maya read-only.", null, "https://gitlab.com/-/user_settings/personal_access_tokens", TK.m("Open GitLab → Preferences → Access tokens → Add new token.", "Tick the api scope (or read_api if you want Maya read-only).", "Copy the token and paste it below."), null, 3200), new YP("linear", "Linear", hp2, 3, "Issues and cycles", TK.m("List issues assigned to you", "Create an issue in a team", "Move an issue to another state"), "A personal API key acting as you, limited to the teams your Linear account can already see.", null, "https://linear.app/settings/api", TK.m("Open Linear → Settings → API → Personal API keys → Create key.", "Copy the key and paste it below."), null, 3200));
    }

    public static YP a(String str) {
        Object obj;
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((YP) obj).a, str)) {
                break;
            }
        }
        return (YP) obj;
    }
}
