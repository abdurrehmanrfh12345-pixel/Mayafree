package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: wm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8408wm2 {
    public static final Map b;
    public static final Set c;
    public static final Set d;
    public static final Set e;
    public static final List f;
    public static final LinkedHashMap g;
    public static final List h;
    public static final List i;
    public final List a;

    static {
        new C3180bt0(16);
        C1727Qp1 i2 = AbstractC4068fQ2.i("whatsapp_send_voice_note", AbstractC7835uU1.f(AbstractC7835uU1.h("apni", "awaaz", "bolo", "usko"), AbstractC7835uU1.h("asks", "by", "goes", "just", "like", "line", "once", "one", "parameter", "person", "see", "short", "speaking", "their", "then", "third")));
        b = Collections.singletonMap(i2.N, i2.O);
        c = AbstractC7835uU1.h("stop", "close", "cancel", "pause", "start", "open", "play", "read", "show", "list", "tell", "send", "create", "make", "write", "type", "search", "find", "delete", "remove", "erase", "undo", "extract", "add", "insert", "save", "store", "say", "speak", "apply", "run", "set", "get");
        d = AbstractC7835uU1.h("find_tool", "run_tool");
        e = AbstractC7835uU1.h("the", "a", "an", "to", "for", "of", "and", "or", "on", "off", "in", "is", "it", "my", "me", "do", "can", "with", "that", "this", "you", "your", "tool", "use", "using", "user", "please", "want", "need", "ka", "ki", "ke", "ko", "se", "pe", "par", "hai", "hain", "kya", "aur", "ya", "mera", "meri", "mere", "tum", "abhi", "bhi", "toh", "jo", "wo", "ye", "yeh", "kar", "karo", "karna", "kro");
        List<C1727Qp1> m = TK.m(AbstractC4068fQ2.i("shatranj", "chess start"), AbstractC4068fQ2.i("chaal", "chess move"), AbstractC4068fQ2.i("ghoda", "chess move knight"), AbstractC4068fQ2.i("wazir", "chess move queen"), AbstractC4068fQ2.i("pyada", "chess move pawn"), AbstractC4068fQ2.i("haathi", "chess move rook"), AbstractC4068fQ2.i("chess", "chess start move"), AbstractC4068fQ2.i("saanp", "snakes start snake"), AbstractC4068fQ2.i("sanp", "snakes start snake"), AbstractC4068fQ2.i("seedhi", "snakes start ladder"), AbstractC4068fQ2.i("sidhi", "snakes start ladder"), AbstractC4068fQ2.i("snake", "snakes start"), AbstractC4068fQ2.i("dice", "snakes ludo roll"), AbstractC4068fQ2.i("pasa", "snakes ludo roll"), AbstractC4068fQ2.i("dais", "snakes ludo roll"), AbstractC4068fQ2.i("goti", "snakes status"), AbstractC4068fQ2.i("ludo", "ludo"), AbstractC4068fQ2.i("ludu", "ludo"), AbstractC4068fQ2.i("carom", "carrom"), AbstractC4068fQ2.i("kairam", "carrom"), AbstractC4068fQ2.i("keram", "carrom"), AbstractC4068fQ2.i("caram", "carrom"), AbstractC4068fQ2.i("striker", "carrom"), AbstractC4068fQ2.i("batti", "torch light flashlight"), AbstractC4068fQ2.i("light", "torch brightness"), AbstractC4068fQ2.i("flashlight", "torch flashlight light"), AbstractC4068fQ2.i("roshni", "brightness"), AbstractC4068fQ2.i("awaaz", "volume sound ringer"), AbstractC4068fQ2.i("aawaz", "volume sound ringer"), AbstractC4068fQ2.i("volume", "volume sound"), AbstractC4068fQ2.i("gaana", "song music"), AbstractC4068fQ2.i("gana", "song music"), AbstractC4068fQ2.i("music", "song music"), AbstractC4068fQ2.i("photo", "photo camera picture"), AbstractC4068fQ2.i("tasveer", "photo camera"), AbstractC4068fQ2.i("screenshot", "screenshot screen image photo picture file send share"), AbstractC4068fQ2.i("dekh", "look see camera watch read scan"), AbstractC4068fQ2.i("dikh", "look see camera show visible"), AbstractC4068fQ2.i("scan", "scan scanner camera look see read"), AbstractC4068fQ2.i("scanner", "scan scanner camera look read"), AbstractC4068fQ2.i("saamne", "camera look see front"), AbstractC4068fQ2.i("samne", "camera look see front"), AbstractC4068fQ2.i("pehchan", "identify recognize camera look"), AbstractC4068fQ2.i("chehra", "face"), AbstractC4068fQ2.i("chehre", "face"), AbstractC4068fQ2.i("chehara", "face"), AbstractC4068fQ2.i("chehron", "face"), AbstractC4068fQ2.i("shakal", "face"), AbstractC4068fQ2.i("shakl", "face"), AbstractC4068fQ2.i("folder", "folder"), AbstractC4068fQ2.i("album", "album folder photos"), AbstractC4068fQ2.i("alag", "separate copy folder"), AbstractC4068fQ2.i("sabko", "everyone"), AbstractC4068fQ2.i("sabhi", "everyone"), AbstractC4068fQ2.i("sabhiko", "everyone"), AbstractC4068fQ2.i("video", "video record camera"), AbstractC4068fQ2.i("yaad", "remember memory reminder"), AbstractC4068fQ2.i("yaad_dilana", "reminder"), AbstractC4068fQ2.i("bhool", "forget"), AbstractC4068fQ2.i("bhoolo", "forget"), AbstractC4068fQ2.i("mausam", "weather"), AbstractC4068fQ2.i("jagah", "location place map"), AbstractC4068fQ2.i("kahan", "location map"), AbstractC4068fQ2.i("raasta", "navigate map"), AbstractC4068fQ2.i("call", "call dial phone"), AbstractC4068fQ2.i("phone", "call phone"), AbstractC4068fQ2.i("kol", "call"), AbstractC4068fQ2.i("kaul", "call"), AbstractC4068fQ2.i("fon", "call phone"), AbstractC4068fQ2.i("vidiyo", "video"), AbstractC4068fQ2.i("vidio", "video"), AbstractC4068fQ2.i("vhatsep", "whatsapp"), AbstractC4068fQ2.i("vhatsaip", "whatsapp"), AbstractC4068fQ2.i("vhatsap", "whatsapp"), AbstractC4068fQ2.i("votsaip", "whatsapp"), AbstractC4068fQ2.i("votsap", "whatsapp"), AbstractC4068fQ2.i("vatsap", "whatsapp"), AbstractC4068fQ2.i("pisi", "pc computer"), AbstractC4068fQ2.i("computer", "pc computer"), AbstractC4068fQ2.i("laptop", "pc computer laptop"), AbstractC4068fQ2.i("kanpyutar", "pc computer"), AbstractC4068fQ2.i("kampyutar", "pc computer"), AbstractC4068fQ2.i("dyuet", "duet"), AbstractC4068fQ2.i("dvit", "duet"), AbstractC4068fQ2.i("dwit", "duet"), AbstractC4068fQ2.i("tvit", "duet"), AbstractC4068fQ2.i("twit", "duet"), AbstractC4068fQ2.i("dvad", "duet"), AbstractC4068fQ2.i("aapas", "duet"), AbstractC4068fQ2.i("apas", "duet"), AbstractC4068fQ2.i("conference", "duet call pc"), AbstractC4068fQ2.i("konfrens", "duet call pc"), AbstractC4068fQ2.i("kanfrens", "duet call pc"), AbstractC4068fQ2.i("konfarens", "duet call pc"), AbstractC4068fQ2.i("kanfarens", "duet call pc"), AbstractC4068fQ2.i("message", "message sms whatsapp"), AbstractC4068fQ2.i("msg", "message sms"), AbstractC4068fQ2.i("hatao", "delete remove"), AbstractC4068fQ2.i("hata", "delete remove"), AbstractC4068fQ2.i("mitao", "delete erase remove"), AbstractC4068fQ2.i("mita", "delete erase remove"), AbstractC4068fQ2.i("udao", "delete remove"), AbstractC4068fQ2.i("delete", "delete remove message clear"), AbstractC4068fQ2.i("unsend", "delete message"), AbstractC4068fQ2.i("wapas", "delete undo"), AbstractC4068fQ2.i("autoreply", "autoreply auto reply chatbot away"), AbstractC4068fQ2.i("chatbot", "autoreply auto reply chatbot"), AbstractC4068fQ2.i("support", "support summary customer"), AbstractC4068fQ2.i("customer", "support summary customer"), AbstractC4068fQ2.i("khudse", "auto automatic"), AbstractC4068fQ2.i("apneaap", "auto automatic"), AbstractC4068fQ2.i("sandesh", "message sms"), AbstractC4068fQ2.i("screen", "screen read"), AbstractC4068fQ2.i("battery", "battery"), AbstractC4068fQ2.i("wifi", "wifi"), AbstractC4068fQ2.i("bluetooth", "bluetooth"), AbstractC4068fQ2.i("file", "file document"), AbstractC4068fQ2.i("document", "document file"), AbstractC4068fQ2.i("resume", "resume document cv"), AbstractC4068fQ2.i("cv", "resume document"), AbstractC4068fQ2.i("biodata", "resume document"), AbstractC4068fQ2.i("badal", "change edit"), AbstractC4068fQ2.i("badl", "change edit"), AbstractC4068fQ2.i("sudhar", "edit fix correct"), AbstractC4068fQ2.i("note", "document note"), AbstractC4068fQ2.i("paisa", "stock"), AbstractC4068fQ2.i("share", "stock share"), AbstractC4068fQ2.i("bhav", "price quote stock market"), AbstractC4068fQ2.i("daam", "price quote stock"), AbstractC4068fQ2.i("keemat", "price quote stock"), AbstractC4068fQ2.i("kimat", "price quote stock"), AbstractC4068fQ2.i("rate", "price quote rate forex crypto"), AbstractC4068fQ2.i("market", "market stock index nifty sensex"), AbstractC4068fQ2.i("bazaar", "market stock index"), AbstractC4068fQ2.i("bazar", "market stock index"), AbstractC4068fQ2.i("nifty", "market index snapshot nifty"), AbstractC4068fQ2.i("sensex", "market index snapshot sensex"), AbstractC4068fQ2.i("stock", "stock market quote"), AbstractC4068fQ2.i("trading", "stock market quote indicators analysis"), AbstractC4068fQ2.i("chart", "chart indicators technical trend"), AbstractC4068fQ2.i("rsi", "indicators technical rsi"), AbstractC4068fQ2.i("crypto", "crypto bitcoin price"), AbstractC4068fQ2.i("bitcoin", "crypto bitcoin price"), AbstractC4068fQ2.i("dollar", "forex rate currency"), AbstractC4068fQ2.i("rupee", "forex rate currency"), AbstractC4068fQ2.i("watchlist", "watchlist stock add"), AbstractC4068fQ2.i("portfolio", "portfolio holdings profit loss"), AbstractC4068fQ2.i("holding", "portfolio holdings"), AbstractC4068fQ2.i("munafa", "portfolio profit loss holdings"), AbstractC4068fQ2.i("nuksan", "portfolio profit loss holdings"), AbstractC4068fQ2.i("profit", "portfolio profit loss holdings"), AbstractC4068fQ2.i("alert", "alert price notify watch"), AbstractC4068fQ2.i("sona", "sleep"), AbstractC4068fQ2.i("neend", "sleep"), AbstractC4068fQ2.i("so", "sleep"), AbstractC4068fQ2.i("band", "stop off close cancel"), AbstractC4068fQ2.i("chalu", "start on play open"), AbstractC4068fQ2.i("chalao", "start play open"), AbstractC4068fQ2.i("kholo", "open"), AbstractC4068fQ2.i("khol", "open"), AbstractC4068fQ2.i("padho", "read"), AbstractC4068fQ2.i("padh", "read"), AbstractC4068fQ2.i("likho", "write type"), AbstractC4068fQ2.i("likh", "write type"), AbstractC4068fQ2.i("bhejo", "send"), AbstractC4068fQ2.i("bhej", "send"), AbstractC4068fQ2.i("dhundo", "search find"), AbstractC4068fQ2.i("dhund", "search find"), AbstractC4068fQ2.i("khojo", "search find"), AbstractC4068fQ2.i("banao", "create make"), AbstractC4068fQ2.i("bana", "create make"), AbstractC4068fQ2.i("setting", "settings"), AbstractC4068fQ2.i("ghar", "home smart"), AbstractC4068fQ2.i("alarm", "alarm"), AbstractC4068fQ2.i("timer", "timer"), AbstractC4068fQ2.i("fan", "smart home fan device"), AbstractC4068fQ2.i("pankha", "smart home fan device"), AbstractC4068fQ2.i("pankhe", "smart home fan device"), AbstractC4068fQ2.i("bulb", "smart home light bulb device"), AbstractC4068fQ2.i("ac", "smart home ac device"), AbstractC4068fQ2.i("tv", "smart home tv device"), AbstractC4068fQ2.i("geyser", "smart home geyser device"), AbstractC4068fQ2.i("plug", "smart home plug device"), AbstractC4068fQ2.i("socket", "smart home plug device"), AbstractC4068fQ2.i("appliance", "smart home device"), AbstractC4068fQ2.i("rok", "stop pause cancel"), AbstractC4068fQ2.i("roko", "stop pause cancel"), AbstractC4068fQ2.i("clipboard", "clipboard copy"), AbstractC4068fQ2.i("copy", "clipboard copy"), AbstractC4068fQ2.i("keyboard", "keyboard keys press shortcut"), AbstractC4068fQ2.i("shortcut", "keyboard keys press shortcut"), AbstractC4068fQ2.i("ctrl", "keyboard keys press shortcut"), AbstractC4068fQ2.i("keys", "keyboard keys press shortcut"), AbstractC4068fQ2.i("email", "email compose"), AbstractC4068fQ2.i("mail", "email compose"), AbstractC4068fQ2.i("gaadi", "driving drive car"), AbstractC4068fQ2.i("gadi", "driving drive car"), AbstractC4068fQ2.i("drive", "driving"), AbstractC4068fQ2.i("lock", "lock device"), AbstractC4068fQ2.i("skill", "skill"), AbstractC4068fQ2.i("macro", "macro task"), AbstractC4068fQ2.i("chhu", "touch guard"), AbstractC4068fQ2.i("chhuye", "touch guard"), AbstractC4068fQ2.i("chhuega", "touch guard"), AbstractC4068fQ2.i("chhuegi", "touch guard"), AbstractC4068fQ2.i("chua", "touch guard"), AbstractC4068fQ2.i("chue", "touch guard"), AbstractC4068fQ2.i("chuega", "touch guard"), AbstractC4068fQ2.i("chuye", "touch guard"), AbstractC4068fQ2.i("task", "macro task agent"), AbstractC4068fQ2.i("repo", "repository github repo code project"), AbstractC4068fQ2.i("repository", "repository github repo project"), AbstractC4068fQ2.i("git", "github git repo commit branch push"), AbstractC4068fQ2.i("github", "github repo issue commit branch pull request"), AbstractC4068fQ2.i("commit", "commit github push code change"), AbstractC4068fQ2.i("branch", "branch github git checkout"), AbstractC4068fQ2.i("push", "push commit github upload"), AbstractC4068fQ2.i("pull", "pull request github pr merge review"), AbstractC4068fQ2.i("pr", "pull request github merge review"), AbstractC4068fQ2.i("merge", "merge pull request github branch"), AbstractC4068fQ2.i("issue", "issue github bug ticket"), AbstractC4068fQ2.i("bug", "issue bug github fix"), AbstractC4068fQ2.i("clone", "clone download repo github local"), AbstractC4068fQ2.i("build", "build actions ci github workflow"), AbstractC4068fQ2.i("ci", "build actions ci github workflow"), AbstractC4068fQ2.i("log", "log actions build error"), AbstractC4068fQ2.i("code", "code github repo file edit"), AbstractC4068fQ2.i("diff", "diff compare commit changes"), AbstractC4068fQ2.i("release", "release tag github version"), AbstractC4068fQ2.i("gist", "gist github snippet share"), AbstractC4068fQ2.i("termux", "termux shell command terminal linux"), AbstractC4068fQ2.i("terminal", "termux shell command terminal"), AbstractC4068fQ2.i("shell", "termux shell command bash"), AbstractC4068fQ2.i("command", "termux shell command run terminal"), AbstractC4068fQ2.i("bash", "termux shell command bash script"), AbstractC4068fQ2.i("linux", "termux linux ubuntu shell"), AbstractC4068fQ2.i("ubuntu", "ubuntu termux proot linux"), AbstractC4068fQ2.i("pkg", "termux package install pkg"), AbstractC4068fQ2.i("apt", "ubuntu apt package install"), AbstractC4068fQ2.i("install", "install app"), AbstractC4068fQ2.i("instal", "install app"), AbstractC4068fQ2.i("instol", "install app"), AbstractC4068fQ2.i("inastol", "install app"), AbstractC4068fQ2.i("inastal", "install app"), AbstractC4068fQ2.i("uninstall", "uninstall app remove"), AbstractC4068fQ2.i("uninstal", "uninstall app remove"), AbstractC4068fQ2.i("aninstal", "uninstall app remove"), AbstractC4068fQ2.i("hermes", "hermes agent termux install run"), AbstractC4068fQ2.i("openclaw", "openclaw agent termux install gateway"), AbstractC4068fQ2.i("claw", "openclaw agent termux"), AbstractC4068fQ2.i("script", "script shell termux file run"), AbstractC4068fQ2.i("output", "output read more scroll log termux"), AbstractC4068fQ2.i("scroll", "read more output page scroll"), AbstractC4068fQ2.i("research", "research deep study investigate"), AbstractC4068fQ2.i("khoj", "research search find"), AbstractC4068fQ2.i("padhai", "research study whiteboard"), AbstractC4068fQ2.i("study", "study whiteboard teach"), AbstractC4068fQ2.i("samjhao", "whiteboard teach explain"), AbstractC4068fQ2.i("board", "whiteboard draw"), AbstractC4068fQ2.i("whiteboard", "whiteboard draw teach"), AbstractC4068fQ2.i("image", "image generate picture draw"), AbstractC4068fQ2.i("banwao", "generate create make"), AbstractC4068fQ2.i("drawing", "image draw generate"), AbstractC4068fQ2.i("chitra", "image picture draw"), AbstractC4068fQ2.i("poster", "image generate picture quote"), AbstractC4068fQ2.i("wallpaper", "wallpaper set"), AbstractC4068fQ2.i("wallpapers", "wallpaper set"), AbstractC4068fQ2.i("walpaper", "wallpaper set"), AbstractC4068fQ2.i("quote", "quote image poster text generate"), AbstractC4068fQ2.i("quotes", "quote image poster text generate"), AbstractC4068fQ2.i("shayari", "quote image poster text generate"), AbstractC4068fQ2.i("suvichar", "quote poster story"), AbstractC4068fQ2.i("bhagwan", "story quote poster"), AbstractC4068fQ2.i("caption", "caption quote text social content create post"), AbstractC4068fQ2.i("daily", "daily story schedule social post"), AbstractC4068fQ2.i("roz", "daily story schedule social roz"), AbstractC4068fQ2.i("schedule", "schedule post social later"), AbstractC4068fQ2.i("idea", "idea suggest story caption social"), AbstractC4068fQ2.i("suggest", "suggest idea story caption"), AbstractC4068fQ2.i("translate", "translate language"), AbstractC4068fQ2.i("paste", "clipboard paste write"), AbstractC4068fQ2.i("recent", "recents apps open"), AbstractC4068fQ2.i("recents", "recents apps open"), AbstractC4068fQ2.i("talkback", "settings accessibility open"), AbstractC4068fQ2.i("focus", "settings do not disturb silent"), AbstractC4068fQ2.i("dnd", "settings do not disturb silent"), AbstractC4068fQ2.i("disturb", "settings do not disturb silent"), AbstractC4068fQ2.i("anuvad", "translate language"), AbstractC4068fQ2.i("aage", "next skip"), AbstractC4068fQ2.i("peeche", "previous back"), AbstractC4068fQ2.i("speed", "internet speed web search"), AbstractC4068fQ2.i("anuvaad", "translate language"), AbstractC4068fQ2.i("matlab", "translate meaning"), AbstractC4068fQ2.i("bhasha", "translate language"), AbstractC4068fQ2.i("news", "news headlines"), AbstractC4068fQ2.i("khabar", "news headlines"), AbstractC4068fQ2.i("samachar", "news headlines"), AbstractC4068fQ2.i("link", "url page read"), AbstractC4068fQ2.i("url", "url page read"), AbstractC4068fQ2.i("website", "url page read website"), AbstractC4068fQ2.i("bhar", "fill form web"), AbstractC4068fQ2.i("bharo", "fill form web"), AbstractC4068fQ2.i("form", "form fill web"), AbstractC4068fQ2.i("jalao", "torch light on"), AbstractC4068fQ2.i("jala", "torch light on"), AbstractC4068fQ2.i("bujhao", "torch light off"), AbstractC4068fQ2.i("bujha", "off stop"), AbstractC4068fQ2.i("lagao", "set apply start"), AbstractC4068fQ2.i("laga", "set apply start"), AbstractC4068fQ2.i("dikhao", "show read list"), AbstractC4068fQ2.i("dikha", "show read list"), AbstractC4068fQ2.i("batao", "read get tell"), AbstractC4068fQ2.i("bata", "read get tell"), AbstractC4068fQ2.i("batana", "announce announcement notify event trigger reminder message alerts"), AbstractC4068fQ2.i("jab", "announce announcement event trigger reminder alerts"), AbstractC4068fQ2.i("trigger", "event trigger announce announcement"), AbstractC4068fQ2.i("chala", "start play open"), AbstractC4068fQ2.i("khola", "open"), AbstractC4068fQ2.i("bheja", "send"), AbstractC4068fQ2.i("banaya", "create make"), AbstractC4068fQ2.i("nikalo", "get read extract"), AbstractC4068fQ2.i("nikal", "get read extract"), AbstractC4068fQ2.i("daalo", "add write insert"), AbstractC4068fQ2.i("daal", "add write insert"), AbstractC4068fQ2.i("rakho", "save store remember"), AbstractC4068fQ2.i("rakh", "save store remember"), AbstractC4068fQ2.i("bolo", "say speak read"), AbstractC4068fQ2.i("sunao", "read play say"), AbstractC4068fQ2.i("mute", "silent ringer volume"), AbstractC4068fQ2.i("silent", "silent ringer volume"), AbstractC4068fQ2.i("unmute", "ringer volume"), AbstractC4068fQ2.i("vibrate", "ringer vibrate"), AbstractC4068fQ2.i("dim", "brightness"), AbstractC4068fQ2.i("snap", "photo camera screenshot"), AbstractC4068fQ2.i("selfie", "photo camera"), AbstractC4068fQ2.i("remind", "reminder alarm"), AbstractC4068fQ2.i("reminder", "reminder alarm"), AbstractC4068fQ2.i("meeting", "calendar event"), AbstractC4068fQ2.i("calendar", "calendar event"), AbstractC4068fQ2.i("event", "calendar event trigger announcement"), AbstractC4068fQ2.i("contact", "contact phone number save"), AbstractC4068fQ2.i("number", "contact phone number"), AbstractC4068fQ2.i("record", "record macro screen"), AbstractC4068fQ2.i("post", "post social instagram facebook"), AbstractC4068fQ2.i("reel", "reel instagram video post"), AbstractC4068fQ2.i("reels", "reel reels instagram"), AbstractC4068fQ2.i("agli", "next"), AbstractC4068fQ2.i("agla", "next"), AbstractC4068fQ2.i("pichhli", "previous"), AbstractC4068fQ2.i("pichli", "previous"), AbstractC4068fQ2.i("pichla", "previous"), AbstractC4068fQ2.i("story", "story instagram post quote image poster"), AbstractC4068fQ2.i("cancel", "stop cancel remove"), AbstractC4068fQ2.i("airplane", "airplane flight mode"), AbstractC4068fQ2.i("flight", "airplane flight mode"), AbstractC4068fQ2.i("hotspot", "hotspot tethering"), AbstractC4068fQ2.i("torch", "torch flashlight light"), AbstractC4068fQ2.i("marketing", "marketing plan campaign business content"), AbstractC4068fQ2.i("prachar", "marketing plan campaign business"), AbstractC4068fQ2.i("campaign", "marketing plan campaign"), AbstractC4068fQ2.i("leads", "leads lead"), AbstractC4068fQ2.i("lead", "lead leads"), AbstractC4068fQ2.i("badhau", "marketing plan campaign"), AbstractC4068fQ2.i("badhana", "marketing plan campaign"), AbstractC4068fQ2.i("badhao", "marketing plan campaign"), AbstractC4068fQ2.i("grow", "marketing plan campaign"), AbstractC4068fQ2.i("enquiry", "lead leads manage"), AbstractC4068fQ2.i("inquiry", "lead leads manage"), AbstractC4068fQ2.i("followup", "followup lead"), AbstractC4068fQ2.i("followups", "followup lead"), AbstractC4068fQ2.i("templates", "template message"), AbstractC4068fQ2.i("grahak", "marketing customers audience business"), AbstractC4068fQ2.i("customers", "marketing audience business"), AbstractC4068fQ2.i("business", "business profile marketing"), AbstractC4068fQ2.i("dukaan", "business profile marketing"), AbstractC4068fQ2.i("dukan", "business profile marketing"), AbstractC4068fQ2.i("brand", "business profile marketing"), AbstractC4068fQ2.i("branding", "business profile marketing"), AbstractC4068fQ2.i("carousel", "carousel content create slide"), AbstractC4068fQ2.i("hashtag", "hashtags content create post"), AbstractC4068fQ2.i("hashtags", "hashtags content create post"), AbstractC4068fQ2.i("hook", "hook content create reel"), AbstractC4068fQ2.i("repurpose", "repurpose content create"), AbstractC4068fQ2.i("approve", "approved content calendar status"), AbstractC4068fQ2.i("publish", "publish content post"), AbstractC4068fQ2.i("keywords", "keyword research"), AbstractC4068fQ2.i("competitors", "competitor research"), AbstractC4068fQ2.i("competition", "competitor research"), AbstractC4068fQ2.i("trends", "trend research"), AbstractC4068fQ2.i("trending", "trend research"), AbstractC4068fQ2.i("ranking", "seo audit keyword"), AbstractC4068fQ2.i("rank", "seo audit keyword"), AbstractC4068fQ2.i("hisaab", "kpi numbers dashboard"), AbstractC4068fQ2.i("hisab", "kpi numbers dashboard"), AbstractC4068fQ2.i("kharcha", "kpi spend numbers"), AbstractC4068fQ2.i("kharch", "kpi spend numbers"), AbstractC4068fQ2.i("cpl", "kpi cost lead"), AbstractC4068fQ2.i("roi", "kpi numbers dashboard"), AbstractC4068fQ2.i("zapier", "webhook n8n workflow"), AbstractC4068fQ2.i("csv", "kpi numbers import marketing"), AbstractC4068fQ2.i("export", "kpi numbers import marketing"), AbstractC4068fQ2.i("sheet", "kpi numbers import marketing"), AbstractC4068fQ2.i("report", "kpi numbers marketing"), AbstractC4068fQ2.i("update", "version"), AbstractC4068fQ2.i("apdet", "update version"), AbstractC4068fQ2.i("apadet", "update version"), AbstractC4068fQ2.i("version", "update version maya"), AbstractC4068fQ2.i("license", "licence"), AbstractC4068fQ2.i("lisens", "licence"), AbstractC4068fQ2.i("laisens", "licence"), AbstractC4068fQ2.i("laisans", "licence"), AbstractC4068fQ2.i("subscription", "licence status"), AbstractC4068fQ2.i("validity", "licence status"), AbstractC4068fQ2.i("expiry", "licence status"), AbstractC4068fQ2.i("premium", "licence"), AbstractC4068fQ2.i("promax", "licence"), AbstractC4068fQ2.i("space", "storage"), AbstractC4068fQ2.i("gb", "storage"), AbstractC4068fQ2.i("block", "block number"), AbstractC4068fQ2.i("blok", "block number"), AbstractC4068fQ2.i("spam", "block number spam"), AbstractC4068fQ2.i("missed", "call history missed"), AbstractC4068fQ2.i("speaker", "speaker call loudspeaker"), AbstractC4068fQ2.i("loudspeaker", "speaker call"), AbstractC4068fQ2.i("spikar", "speaker call"), AbstractC4068fQ2.i("earpiece", "speaker call earpiece"), AbstractC4068fQ2.i("aninstol", "uninstall app remove"), AbstractC4068fQ2.i("volapepar", "wallpaper set"), AbstractC4068fQ2.i("valapepar", "wallpaper set"), AbstractC4068fQ2.i("storej", "storage"), AbstractC4068fQ2.i("histri", "history call"), AbstractC4068fQ2.i("stetas", "status"));
        f = m;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (C1727Qp1 c1727Qp1 : m) {
            String str = (String) c1727Qp1.N;
            Object obj = linkedHashMap.get(str);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(str, obj);
            }
            ((List) obj).add((String) c1727Qp1.O);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(CP0.e(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                YK.w(AbstractC1564Pa2.d0((String) it.next(), new char[]{' '}, 0, 6), arrayList);
            }
            linkedHashMap2.put(key, SK.R(SK.E(arrayList), " ", null, null, null, 62));
        }
        g = linkedHashMap2;
        h = TK.m(AbstractC4068fQ2.i("chess sikha", "chess lesson"), AbstractC4068fQ2.i("chess seekh", "chess lesson"), AbstractC4068fQ2.i("chess kaise", "chess lesson"), AbstractC4068fQ2.i("shatranj sikha", "chess lesson"), AbstractC4068fQ2.i("agla lesson", "chess lesson"), AbstractC4068fQ2.i("meri jagah", "play move for me"), AbstractC4068fQ2.i("tu chal", "play move for me"), AbstractC4068fQ2.i("tum chal", "play move for me"), AbstractC4068fQ2.i("kya chalu", "play suggest chess hint"), AbstractC4068fQ2.i("jagah phenk", "snakes roll"), AbstractC4068fQ2.i("kaun aage", "snakes status"), AbstractC4068fQ2.i("game band", "snakes quit"), AbstractC4068fQ2.i("dost ko bula", "play invite friend"), AbstractC4068fQ2.i("game pe bula", "play invite friend"), AbstractC4068fQ2.i("khelne bula", "play invite friend"), AbstractC4068fQ2.i("invite accept", "play answer invite"), AbstractC4068fQ2.i("dost online", "play friends"), AbstractC4068fQ2.i("ludo ke liye bula", "play invite friend"), AbstractC4068fQ2.i("carrom ke liye bula", "play invite friend"), AbstractC4068fQ2.i("chess ke liye bula", "play invite friend"), AbstractC4068fQ2.i("online kisi se", "play find match"), AbstractC4068fQ2.i("random log", "play find match"), AbstractC4068fQ2.i("random match", "play find match"), AbstractC4068fQ2.i("random khiladi", "play find match"), AbstractC4068fQ2.i("anjaan log", "play find match"), AbstractC4068fQ2.i("ludo khel", "ludo start"), AbstractC4068fQ2.i("ludo laga", "ludo start"), AbstractC4068fQ2.i("ludo shuru", "ludo start"), AbstractC4068fQ2.i("ludo chalu", "ludo start"), AbstractC4068fQ2.i("ludo ho jaye", "ludo start"), AbstractC4068fQ2.i("ek ludo", "ludo start"), AbstractC4068fQ2.i("loodo khel", "ludo start"), AbstractC4068fQ2.i("goti chal", "ludo move chalao"), AbstractC4068fQ2.i("goti nikal", "ludo move chalao"), AbstractC4068fQ2.i("goti bahar", "ludo move chalao"), AbstractC4068fQ2.i("goti aage", "ludo move chalao"), AbstractC4068fQ2.i("goti kaat", "ludo move chalao"), AbstractC4068fQ2.i("goti maar", "ludo move chalao"), AbstractC4068fQ2.i("wali goti", "ludo move chalao"), AbstractC4068fQ2.i("laal goti", "ludo move chalao"), AbstractC4068fQ2.i("lal goti", "ludo move chalao"), AbstractC4068fQ2.i("hari goti", "ludo move chalao"), AbstractC4068fQ2.i("hara goti", "ludo move chalao"), AbstractC4068fQ2.i("peeli goti", "ludo move chalao"), AbstractC4068fQ2.i("pili goti", "ludo move chalao"), AbstractC4068fQ2.i("neeli goti", "ludo move chalao"), AbstractC4068fQ2.i("nili goti", "ludo move chalao"), AbstractC4068fQ2.i("pehli goti", "ludo move chalao"), AbstractC4068fQ2.i("pahli goti", "ludo move chalao"), AbstractC4068fQ2.i("dusri goti", "ludo move chalao"), AbstractC4068fQ2.i("doosri goti", "ludo move chalao"), AbstractC4068fQ2.i("teesri goti", "ludo move chalao"), AbstractC4068fQ2.i("tisri goti", "ludo move chalao"), AbstractC4068fQ2.i("chauthi goti", "ludo move chalao"), AbstractC4068fQ2.i("chothi goti", "ludo move chalao"), AbstractC4068fQ2.i("nayi goti", "ludo move chalao"), AbstractC4068fQ2.i("nai goti", "ludo move chalao"), AbstractC4068fQ2.i("gotee chal", "ludo move chalao"), AbstractC4068fQ2.i("gotee nikal", "ludo move chalao"), AbstractC4068fQ2.i("lal gotee", "ludo move chalao"), AbstractC4068fQ2.i("goti ghar", "ludo status"), AbstractC4068fQ2.i("gotiyan kahan", "ludo status"), AbstractC4068fQ2.i("ludo band", "ludo quit"), AbstractC4068fQ2.i("ludo chhod", "ludo quit"), AbstractC4068fQ2.i("ludo khatam", "ludo quit"), AbstractC4068fQ2.i("carrom khel", "carrom start"), AbstractC4068fQ2.i("carrom laga", "carrom start"), AbstractC4068fQ2.i("carrom shuru", "carrom start"), AbstractC4068fQ2.i("carrom ho jaye", "carrom start"), AbstractC4068fQ2.i("ek carrom", "carrom start"), AbstractC4068fQ2.i("kairam khel", "carrom start"), AbstractC4068fQ2.i("carom khel", "carrom start"), AbstractC4068fQ2.i("keram khel", "carrom start"), AbstractC4068fQ2.i("caram khel", "carrom start"), AbstractC4068fQ2.i("shot bata", "carrom suggest"), AbstractC4068fQ2.i("achha shot", "carrom suggest"), AbstractC4068fQ2.i("kahan se maar", "carrom suggest"), AbstractC4068fQ2.i("jagah shot", "carrom play for me"), AbstractC4068fQ2.i("shot maar de", "carrom play for me"), AbstractC4068fQ2.i("shot maar do", "carrom play for me"), AbstractC4068fQ2.i("tum maaro", "carrom play for me"), AbstractC4068fQ2.i("queen kiski", "carrom status"), AbstractC4068fQ2.i("carrom ka score", "carrom status"), AbstractC4068fQ2.i("carrom score", "carrom status"), AbstractC4068fQ2.i("carrom band", "carrom resign"), AbstractC4068fQ2.i("carrom chhod", "carrom resign"), AbstractC4068fQ2.i("jo jo hai", "everyone"), AbstractC4068fQ2.i("jisme jo", "everyone"), AbstractC4068fQ2.i("jo jo log", "everyone"), AbstractC4068fQ2.i("sab ko", "everyone"), AbstractC4068fQ2.i("sab log", "everyone"), AbstractC4068fQ2.i("sabhi ko", "everyone"), AbstractC4068fQ2.i("dono maya", "duet"), AbstractC4068fQ2.i("donon maya", "duet"), AbstractC4068fQ2.i("dono maayaa", "duet"), AbstractC4068fQ2.i("donon maayaa", "duet"), AbstractC4068fQ2.i("tum dono", "duet"), AbstractC4068fQ2.i("tum donon", "duet"), AbstractC4068fQ2.i("maya se mila", "duet"), AbstractC4068fQ2.i("maya ko mila", "duet"), AbstractC4068fQ2.i("maayaa se mila", "duet"), AbstractC4068fQ2.i("maayaa ko mila", "duet"), AbstractC4068fQ2.i("ek dusre se", "duet"), AbstractC4068fQ2.i("ek doosre se", "duet"), AbstractC4068fQ2.i("pee see", "pc"), AbstractC4068fQ2.i("pi si", "pc"), AbstractC4068fQ2.i("pc pe call", "my"), AbstractC4068fQ2.i("pc par call", "my"), AbstractC4068fQ2.i("pc ko call", "my"), AbstractC4068fQ2.i("pc pe kol", "my"), AbstractC4068fQ2.i("pc ko kol", "my"), AbstractC4068fQ2.i("peesee pe kol", "my"), AbstractC4068fQ2.i("peesee par kol", "my"), AbstractC4068fQ2.i("peesee ko kol", "my"), AbstractC4068fQ2.i("computer pe call", "my"), AbstractC4068fQ2.i("computer par call", "my"), AbstractC4068fQ2.i("computer ko call", "my"), AbstractC4068fQ2.i("maya se baat kara", "my"), AbstractC4068fQ2.i("maya se baat karva", "my"), AbstractC4068fQ2.i("maya se baat karwa", "my"), AbstractC4068fQ2.i("maayaa se baat kara", "my"), AbstractC4068fQ2.i("god mod", "touch guard"), AbstractC4068fQ2.i("phone chori", "touch guard"), AbstractC4068fQ2.i("mobile chori", "touch guard"), AbstractC4068fQ2.i("phone ki rakhwali", "touch guard"), AbstractC4068fQ2.i("phone pe nazar", "touch guard"), AbstractC4068fQ2.i("phone pe nigrani", "touch guard"), AbstractC4068fQ2.i("kisne mera phone utha", "touch guard report"), AbstractC4068fQ2.i("kisne phone utha", "touch guard report"), AbstractC4068fQ2.i("mera phone kisne utha", "touch guard report"), AbstractC4068fQ2.i("phone kisne utha", "touch guard report"), AbstractC4068fQ2.i("kisne mera mobile utha", "touch guard report"), AbstractC4068fQ2.i("mobile kisne utha", "touch guard report"), AbstractC4068fQ2.i("kisne mera phone chhu", "touch guard report"), AbstractC4068fQ2.i("mera phone kisne chhu", "touch guard report"), AbstractC4068fQ2.i("phone kisne chhu", "touch guard report"), AbstractC4068fQ2.i("kisne mera phone chu", "touch guard report"), AbstractC4068fQ2.i("darwaze pe", "watchman mode"), AbstractC4068fQ2.i("darwaze par", "watchman mode"), AbstractC4068fQ2.i("darwaza dekh", "watchman mode"), AbstractC4068fQ2.i("darwaze pe nazar", "watchman mode"), AbstractC4068fQ2.i("koi aaye to", "watchman mode"), AbstractC4068fQ2.i("koi aye to", "watchman mode"), AbstractC4068fQ2.i("koi aata hai to", "watchman mode"), AbstractC4068fQ2.i("koi aata to", "watchman mode"), AbstractC4068fQ2.i("kaun aaya", "watchman mode"), AbstractC4068fQ2.i("kaun aya", "watchman mode"), AbstractC4068fQ2.i("kaun kaun aaya", "watchman mode"), AbstractC4068fQ2.i("ghar ki nigrani", "watchman mode"), AbstractC4068fQ2.i("ghar pe nazar", "watchman mode"), AbstractC4068fQ2.i("ghar par nazar", "watchman mode"), AbstractC4068fQ2.i("ghar ki rakhwali", "watchman mode"), AbstractC4068fQ2.i("kamre pe nazar", "watchman mode"), AbstractC4068fQ2.i("status laga", "story quote poster image"), AbstractC4068fQ2.i("status daal", "story quote poster image"), AbstractC4068fQ2.i("status pe", "story quote poster image"), AbstractC4068fQ2.i("status par", "story quote poster image"), AbstractC4068fQ2.i("status me", "story quote poster image"), AbstractC4068fQ2.i("status bana", "story quote poster image"), AbstractC4068fQ2.i("status ke liye", "story quote poster image"), AbstractC4068fQ2.i("whatsapp status", "story quote poster image"), AbstractC4068fQ2.i("mera plan", "licence status"), AbstractC4068fQ2.i("meri plan", "licence status"), AbstractC4068fQ2.i("plan kya", "licence status"), AbstractC4068fQ2.i("kaunsa plan", "licence status"), AbstractC4068fQ2.i("konsa plan", "licence status"), AbstractC4068fQ2.i("plan kab", "licence status"), AbstractC4068fQ2.i("pro max", "licence status"), AbstractC4068fQ2.i("mera status", "licence status"), AbstractC4068fQ2.i("status kya", "licence status"), AbstractC4068fQ2.i("free minute", "licence status"), AbstractC4068fQ2.i("minute bache", "licence status"), AbstractC4068fQ2.i("minutes bache", "licence status"), AbstractC4068fQ2.i("minute bacha", "licence status"), AbstractC4068fQ2.i("minutes bacha", "licence status"), AbstractC4068fQ2.i("phone ki memory", "storage status"), AbstractC4068fQ2.i("phone memory", "storage status"), AbstractC4068fQ2.i("memory full", "storage status"), AbstractC4068fQ2.i("memory kitni", "storage status"), AbstractC4068fQ2.i("memory bachi", "storage status"), AbstractC4068fQ2.i("memory khali", "storage status"), AbstractC4068fQ2.i("jagah nahi", "storage status"), AbstractC4068fQ2.i("jagah kitni", "storage status"), AbstractC4068fQ2.i("jagah bachi", "storage status"), AbstractC4068fQ2.i("jagah khali", "storage status"), AbstractC4068fQ2.i("jagah full", "storage status"), AbstractC4068fQ2.i("app update", "maya check update"), AbstractC4068fQ2.i("app ka update", "maya check update"), AbstractC4068fQ2.i("maya update", "maya check update"), AbstractC4068fQ2.i("maya ka update", "maya check update"), AbstractC4068fQ2.i("update aaya", "maya check update"), AbstractC4068fQ2.i("update hai kya", "maya check update"), AbstractC4068fQ2.i("naya update", "maya check update"), AbstractC4068fQ2.i("naya version", "maya check update"), AbstractC4068fQ2.i("latest version", "maya check update"), AbstractC4068fQ2.i("apni setting", "maya settings"), AbstractC4068fQ2.i("teri setting", "maya settings"), AbstractC4068fQ2.i("tumhari setting", "maya settings"), AbstractC4068fQ2.i("maya ki setting", "maya settings"), AbstractC4068fQ2.i("maya ka setting", "maya settings"), AbstractC4068fQ2.i("app ki setting", "maya settings"), AbstractC4068fQ2.i("app ka setting", "maya settings"), AbstractC4068fQ2.i("setting badal", "maya settings change"), AbstractC4068fQ2.i("setting change", "maya settings change"), AbstractC4068fQ2.i("setting chalu", "maya settings"), AbstractC4068fQ2.i("awaaz badal", "maya settings voice"), AbstractC4068fQ2.i("aawaz badal", "maya settings voice"), AbstractC4068fQ2.i("awaz badal", "maya settings voice"), AbstractC4068fQ2.i("voice badal", "maya settings voice"), AbstractC4068fQ2.i("voice change", "maya settings voice"), AbstractC4068fQ2.i("apni awaaz", "maya settings voice"), AbstractC4068fQ2.i("teri awaaz", "maya settings voice"), AbstractC4068fQ2.i("tumhari awaaz", "maya settings voice"), AbstractC4068fQ2.i("dusri awaaz", "maya settings voice"), AbstractC4068fQ2.i("doosri awaaz", "maya settings voice"), AbstractC4068fQ2.i("language badal", "maya settings language"), AbstractC4068fQ2.i("bhasha badal", "maya settings language"), AbstractC4068fQ2.i("language change", "maya settings language"), AbstractC4068fQ2.i("theme badal", "maya settings theme"), AbstractC4068fQ2.i("rang badal", "maya settings theme"), AbstractC4068fQ2.i("dark mode", "maya settings theme"), AbstractC4068fQ2.i("light mode", "maya settings theme"), AbstractC4068fQ2.i("text bada", "maya settings theme text size"), AbstractC4068fQ2.i("text chhota", "maya settings theme text size"), AbstractC4068fQ2.i("battery saver", "maya settings battery saver"), AbstractC4068fQ2.i("wake word", "maya settings wake word"), AbstractC4068fQ2.i("hey maya band", "maya settings wake word battery saver"), AbstractC4068fQ2.i("voice note bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("voice note send", "voice note whatsapp send"), AbstractC4068fQ2.i("voice message bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("voice message send", "voice note whatsapp send"), AbstractC4068fQ2.i("voice msg bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("voice me bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("vois not bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("vois maisej bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("awaaz me bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("aawaz me bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("awaz me bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("awaaz mein bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("aavaaj me bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("apni awaaz me bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("bol ke bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("bolke bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("bol kar bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("record karke bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("audio bhej", "voice note whatsapp send"), AbstractC4068fQ2.i("audio message", "voice note whatsapp send"), AbstractC4068fQ2.i("sleep timer", "maya settings sleep timer"), AbstractC4068fQ2.i("typing speed", "maya settings typing"), AbstractC4068fQ2.i("maya ka page", "maya settings open page"), AbstractC4068fQ2.i("settings ka page", "maya settings open page"), AbstractC4068fQ2.i("download app", "install app"), AbstractC4068fQ2.i("download an app", "install app"), AbstractC4068fQ2.i("download the app", "install app"), AbstractC4068fQ2.i("download a game", "install app"), AbstractC4068fQ2.i("download game", "install app"), AbstractC4068fQ2.i("app download", "install app"), AbstractC4068fQ2.i("game download", "install app"), AbstractC4068fQ2.i("play store", "install app"), AbstractC4068fQ2.i("playstore", "install app"), AbstractC4068fQ2.i("ple stor", "install app"), AbstractC4068fQ2.i("aip daunalod", "install app"), AbstractC4068fQ2.i("gem daunalod", "install app"), AbstractC4068fQ2.i("aip ko daunalod", "install app"), AbstractC4068fQ2.i("gem ko daunalod", "install app"), AbstractC4068fQ2.i("change voice", "maya settings voice"), AbstractC4068fQ2.i("change your voice", "maya settings voice"), AbstractC4068fQ2.i("change the voice", "maya settings voice"), AbstractC4068fQ2.i("change my voice", "maya settings voice"), AbstractC4068fQ2.i("change maya", "maya settings"), AbstractC4068fQ2.i("switch voice", "maya settings voice"), AbstractC4068fQ2.i("voice pitch", "maya settings voice"), AbstractC4068fQ2.i("voice tone", "maya settings voice"), AbstractC4068fQ2.i("male voice", "maya settings voice persona switch"), AbstractC4068fQ2.i("female voice", "maya settings voice persona switch"), AbstractC4068fQ2.i("voice to male", "maya settings voice persona switch"), AbstractC4068fQ2.i("voice to female", "maya settings voice persona switch"), AbstractC4068fQ2.i("assistant name", "maya settings assistant"), AbstractC4068fQ2.i("assistant nickname", "maya settings assistant"), AbstractC4068fQ2.i("assistant display name", "maya settings assistant"), AbstractC4068fQ2.i("assistant ka naam", "maya settings assistant"), AbstractC4068fQ2.i("your name", "maya settings assistant"), AbstractC4068fQ2.i("rename assistant", "maya settings assistant"), AbstractC4068fQ2.i("rename maya", "maya settings assistant"), AbstractC4068fQ2.i("rename yourself", "maya settings assistant"), AbstractC4068fQ2.i("tumhara naam", "maya settings assistant"), AbstractC4068fQ2.i("tera naam", "maya settings assistant"), AbstractC4068fQ2.i("aapka naam", "maya settings assistant"), AbstractC4068fQ2.i("apna naam", "maya settings assistant"), AbstractC4068fQ2.i("maya ka naam", "maya settings assistant"), AbstractC4068fQ2.i("tumhara nam", "maya settings assistant"), AbstractC4068fQ2.i("tera nam", "maya settings assistant"), AbstractC4068fQ2.i("aapaka nam", "maya settings assistant"), AbstractC4068fQ2.i("apana nam", "maya settings assistant"), AbstractC4068fQ2.i("aavaj badal", "maya settings voice"), AbstractC4068fQ2.i("aavaj chenj", "maya settings voice"), AbstractC4068fQ2.i("awaaz change", "maya settings voice"), AbstractC4068fQ2.i("vois chenj", "maya settings voice"), AbstractC4068fQ2.i("vois badal", "maya settings voice"), AbstractC4068fQ2.i("apanee aavaj", "maya settings voice"), AbstractC4068fQ2.i("tumharee aavaj", "maya settings voice"), AbstractC4068fQ2.i("teree aavaj", "maya settings voice"), AbstractC4068fQ2.i("ladke ki awaaz", "maya settings voice persona switch"), AbstractC4068fQ2.i("ladki ki awaaz", "maya settings voice persona switch"), AbstractC4068fQ2.i("ladake kee aavaj", "maya settings voice persona switch"), AbstractC4068fQ2.i("update resume", "update document"), AbstractC4068fQ2.i("update the resume", "update document"), AbstractC4068fQ2.i("update my resume", "update document"), AbstractC4068fQ2.i("edit resume", "update document"), AbstractC4068fQ2.i("edit the resume", "update document"), AbstractC4068fQ2.i("edit my resume", "update document"), AbstractC4068fQ2.i("change resume", "update document"), AbstractC4068fQ2.i("change the resume", "update document"), AbstractC4068fQ2.i("modify resume", "update document"), AbstractC4068fQ2.i("add to resume", "update document"), AbstractC4068fQ2.i("add to the resume", "update document"), AbstractC4068fQ2.i("add to my resume", "update document"), AbstractC4068fQ2.i("update cv", "update document"), AbstractC4068fQ2.i("edit cv", "update document"), AbstractC4068fQ2.i("update document", "update document"), AbstractC4068fQ2.i("update the document", "update document"), AbstractC4068fQ2.i("edit document", "update document"), AbstractC4068fQ2.i("edit the document", "update document"), AbstractC4068fQ2.i("modify document", "update document"), AbstractC4068fQ2.i("change document", "update document"), AbstractC4068fQ2.i("change the document", "update document"), AbstractC4068fQ2.i("add to document", "update document"), AbstractC4068fQ2.i("add to the document", "update document"), AbstractC4068fQ2.i("resume update", "update document"), AbstractC4068fQ2.i("resume edit", "update document"), AbstractC4068fQ2.i("resume badal", "update document"), AbstractC4068fQ2.i("resume sudhar", "update document"), AbstractC4068fQ2.i("resume change", "update document"), AbstractC4068fQ2.i("resume me add", "update document"), AbstractC4068fQ2.i("resume me jod", "update document"), AbstractC4068fQ2.i("resume me daal", "update document"), AbstractC4068fQ2.i("cv update", "update document"), AbstractC4068fQ2.i("cv me jod", "update document"), AbstractC4068fQ2.i("cv me add", "update document"), AbstractC4068fQ2.i("biodata me jod", "update document"), AbstractC4068fQ2.i("document update", "update document"), AbstractC4068fQ2.i("document edit", "update document"), AbstractC4068fQ2.i("document badal", "update document"), AbstractC4068fQ2.i("document sudhar", "update document"), AbstractC4068fQ2.i("document me jod", "update document"), AbstractC4068fQ2.i("document me add", "update document"), AbstractC4068fQ2.i("document me daal", "update document"));
        i = TK.m("karna", "karke", "karo", "kar", "dijiye", "dena", "diya", "deti", "dete", "raha", "rahi", "rahe", "liya", "lena", "do", "na", "ne", "ta", "ti", "te", "ya", "o", "a", "e");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.Set] */
    public C8408wm2(JSONArray jSONArray) {
        JSONObject optJSONObject;
        Set set;
        C5040jJ0 c5040jJ0 = new C5040jJ0();
        int length = jSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject optJSONObject2 = jSONArray.optJSONObject(i2);
            if (optJSONObject2 != null) {
                String optString = optJSONObject2.optString("name");
                if (!AbstractC2396Xa2.p(optString) && !d.contains(optString)) {
                    String obj = AbstractC1564Pa2.s0(optJSONObject2.optString("description").replace('\n', ' ')).toString();
                    JSONObject optJSONObject3 = optJSONObject2.optJSONObject("parameters");
                    M30 m30 = M30.N;
                    String str = "";
                    if (optJSONObject3 != null && (optJSONObject = optJSONObject3.optJSONObject("properties")) != null) {
                        JSONArray optJSONArray = optJSONObject3.optJSONArray("required");
                        if (optJSONArray != null) {
                            C9204zy0 v = BU2.v(0, optJSONArray.length());
                            ArrayList arrayList = new ArrayList(UK.t(v, 10));
                            C8954yy0 it = v.iterator();
                            while (it.P) {
                                arrayList.add(optJSONArray.optString(it.a()));
                            }
                            set = SK.t0(arrayList);
                        } else {
                            set = m30;
                        }
                        str = XT1.i(XT1.d(optJSONObject.keys()), ", ", new C6610pa1(optJSONObject, set, 1), 30);
                    }
                    Set t = C3180bt0.t(optString + " " + obj);
                    ?? r10 = (Set) b.get(optString);
                    c5040jJ0.add(new C7158rm2(optString, obj, str, AbstractC7835uU1.e(t, r10 != 0 ? r10 : m30)));
                }
            }
        }
        C5040jJ0 e2 = AbstractC4716i03.e(c5040jJ0);
        this.a = e2;
        int e3 = CP0.e(UK.t(e2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(e3 < 16 ? 16 : e3);
        ListIterator listIterator = e2.listIterator(0);
        while (true) {
            C7910un0 c7910un0 = (C7910un0) listIterator;
            if (!c7910un0.hasNext()) {
                return;
            }
            Object next = c7910un0.next();
            linkedHashMap.put(((C7158rm2) next).a, next);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C7908um2 a(C8408wm2 c8408wm2, C7158rm2 c7158rm2, C4275gF2 c4275gF2) {
        Set set;
        int i2;
        int i3;
        c8408wm2.getClass();
        List d0 = AbstractC1564Pa2.d0(c7158rm2.a, new char[]{'_'}, 0, 6);
        Iterator it = ((Set) c4275gF2.O).iterator();
        int i4 = 0;
        int i5 = 0;
        boolean z = false;
        while (true) {
            boolean hasNext = it.hasNext();
            set = c7158rm2.d;
            if (!hasNext) {
                break;
            }
            String str = (String) it.next();
            if (d0.contains(str)) {
                i3 = 10;
            } else {
                if (str.length() >= 3 && !d0.isEmpty()) {
                    Iterator it2 = d0.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC2396Xa2.u((String) it2.next(), str, false)) {
                            i3 = 6;
                            break;
                        }
                    }
                }
                i3 = set.contains(str) ? 4 : 0;
            }
            if (i3 > 0) {
                i5++;
            }
            if (i3 >= 6) {
                z = true;
            }
            i4 += i3;
        }
        for (String str2 : (Set) c4275gF2.P) {
            boolean contains = c.contains(str2);
            if (d0.contains(str2)) {
                if (!contains) {
                    i2 = 6;
                    if (i2 >= 6) {
                        z = true;
                    }
                    i4 += i2;
                }
                i2 = 3;
                if (i2 >= 6) {
                }
                i4 += i2;
            } else {
                if (str2.length() >= 3 && !d0.isEmpty()) {
                    Iterator it3 = d0.iterator();
                    while (it3.hasNext()) {
                        if (AbstractC2396Xa2.u((String) it3.next(), str2, false)) {
                            i2 = 3;
                            break;
                        }
                    }
                }
                i2 = set.contains(str2) ? 1 : 0;
                if (i2 >= 6) {
                }
                i4 += i2;
            }
        }
        return new C7908um2(i4, i5, z);
    }

    public static C7408sm2 b(C8408wm2 c8408wm2, String str) {
        c8408wm2.getClass();
        C4275gF2 g2 = C3180bt0.g(C3180bt0.t(str), C3180bt0.b(str));
        Collection c2 = (((Set) g2.O).isEmpty() && ((Set) g2.P).isEmpty()) ? H30.N : c8408wm2.c(8, new C8158vm2(c8408wm2, g2, 1));
        if (!c2.isEmpty()) {
            Iterator it = c2.iterator();
            while (it.hasNext()) {
                if (((C7658tm2) it.next()).c) {
                    ArrayList arrayList = new ArrayList(UK.t(c2, 10));
                    Iterator it2 = c2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(((C7658tm2) it2.next()).a);
                    }
                    return new C7408sm2(arrayList, false);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(c2, 10));
        Iterator it3 = c2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(((C7658tm2) it3.next()).a);
        }
        ArrayList d0 = SK.d0(c8408wm2.e(8, str), arrayList2);
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = d0.iterator();
        while (it4.hasNext()) {
            Object next = it4.next();
            if (hashSet.add(((C7158rm2) next).a)) {
                arrayList3.add(next);
            }
        }
        return new C7408sm2(SK.l0(arrayList3, 8), !r5.isEmpty());
    }

    public final ArrayList c(int i2, InterfaceC0543Ff0 interfaceC0543Ff0) {
        List<C7158rm2> list = this.a;
        ArrayList arrayList = new ArrayList(UK.t(list, 10));
        for (C7158rm2 c7158rm2 : list) {
            arrayList.add(new C1727Qp1(c7158rm2, interfaceC0543Ff0.l(c7158rm2)));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C7908um2) ((C1727Qp1) next).O).a > 0) {
                arrayList2.add(next);
            }
        }
        List<C1727Qp1> l0 = SK.l0(SK.k0(arrayList2, new C6324oR1(new C6324oR1(new C6324oR1(new Z52(10), 7), 5), 6)), i2);
        ArrayList arrayList3 = new ArrayList(UK.t(l0, 10));
        for (C1727Qp1 c1727Qp1 : l0) {
            C7158rm2 c7158rm22 = (C7158rm2) c1727Qp1.N;
            C7908um2 c7908um2 = (C7908um2) c1727Qp1.O;
            arrayList3.add(new C7658tm2(c7158rm22, c7908um2.a, c7908um2.c));
        }
        return arrayList3;
    }

    public final ArrayList d(int i2, String str) {
        C4275gF2 g2 = C3180bt0.g(C3180bt0.t(str), C3180bt0.b(str));
        Iterable<C7658tm2> c2 = (((Set) g2.O).isEmpty() && ((Set) g2.P).isEmpty()) ? H30.N : c(i2, new C8158vm2(this, g2, 1));
        ArrayList arrayList = new ArrayList(UK.t(c2, 10));
        for (C7658tm2 c7658tm2 : c2) {
            arrayList.add(new C1727Qp1(c7658tm2.a, Integer.valueOf(c7658tm2.b)));
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((C7158rm2) ((C1727Qp1) it.next()).N);
        }
        return arrayList2;
    }

    public final List e(int i2, String str) {
        Set t = C3180bt0.t(str);
        H30 h30 = H30.N;
        LinkedHashSet f2 = AbstractC7835uU1.f(t, (Set) C3180bt0.g(t, h30).P);
        ArrayList arrayList = new ArrayList();
        Iterator it = t.iterator();
        while (it.hasNext()) {
            YK.w(C3180bt0.r((String) it.next()), arrayList);
        }
        LinkedHashSet f3 = AbstractC7835uU1.f(AbstractC7835uU1.f(f2, arrayList), C3180bt0.b(str));
        if (f3.isEmpty()) {
            return h30;
        }
        ArrayList c2 = c(i2, new C6401ok2(3, this, f3));
        ArrayList arrayList2 = new ArrayList(UK.t(c2, 10));
        Iterator it2 = c2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C7658tm2) it2.next()).a);
        }
        return arrayList2;
    }
}
