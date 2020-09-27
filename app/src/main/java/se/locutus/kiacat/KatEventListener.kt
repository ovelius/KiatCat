package se.locutus.kiacat

import com.lge.ivi.IVIMessage
import com.lge.ivi.OnIVIMessageListener
import com.lge.ivi.eIVIMessage
import com.lge.ivi.message.MicomKeyEvent
import se.locutus.kiacat.BackgroundManager.Companion.MUTE_KEY_POPUP
import java.lang.Exception
import android.support.v4.content.ContextCompat.startActivity
import android.content.Intent



class KatEventListener(private val manager : BackgroundManager) : OnIVIMessageListener() {
    override fun onIVIMessage(m: IVIMessage?) {
        try {
            if (m != null) {
                manager.Log("Got message $m")
                if (manager.prefs.getBoolean(MUTE_KEY_POPUP, false)) {
                    if (m.messageID() == eIVIMessage.MICOM_KEY_EVENT.id) {
                        val msg = m as MicomKeyEvent
                        manager.Log("Got MicomKeyEvent $msg")
                        if (msg.key == MicomKeyEvent.Key.KEY_2 && msg.info == MicomKeyEvent.Info.PRESS_LONG) {
                            val main = Intent(manager, MainActivity::class.java)
                            main.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                            manager.startActivity(main)
                        }
                    }
                }
            }
        } catch (e : Exception) {
            manager.Log("Failed to handle message $m error: $e")
        }
    }


    /*
    public void onIVIMessage(IVIMessage iVIMessage) {
        switch (C0338l.f1755l[eIVIMessage.getEClass(iVIMessage.id()).ordinal()]) {
            case 1:
            this.f1752aW.m51a((PeriodicAvnStatus) iVIMessage);
            if (this.f1752aW.f79aB == 0) {
                this.f1752aW.m78i();
                return;
            }
            return;
            case 2:
            this.f1752aW.m45a((AskCarIf) iVIMessage);
            return;
            case 3:
            this.f1752aW.m50a((EtcStatusChangeEvent) iVIMessage);
            return;
            case 4:
            this.f1752aW.m49a((EtcAccSignalEvent) iVIMessage);
            return;
            case 5:
            this.f1752aW.m52a((TcuTypeEvent) iVIMessage);
            return;
            case 6:
            this.f1752aW.m47a((AskTcuTypeResponse) iVIMessage);
            return;
            case 7:
            this.f1752aW.m54a((TransMissionInfoEvent) iVIMessage);
            return;
            case 8:
            this.f1752aW.m46a((AskDrivingrestrictionInfoResponse) iVIMessage);
            return;
            case 9:
            if (this.f1752aW.f84aG) {
                this.f1752aW.m53a((TmuEventRheostatState) iVIMessage);
                return;
            }
            return;
            case IPodManager.QUERY_TYPE_COMPOSER_ALBUM /*10*/:
            this.f1752aW.m48a((CanGwChassisPe1) iVIMessage);
            return;
            default:
            Slog.v("CarInfoService", "Unexpected message");
            return;
        }
    } */
}