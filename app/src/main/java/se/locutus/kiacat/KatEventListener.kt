package se.locutus.kiacat

import com.lge.ivi.IVIMessage
import com.lge.ivi.OnIVIMessageListener
import com.lge.ivi.eIVIMessage
import com.lge.ivi.message.MicomKeyEvent
import se.locutus.kiacat.BackgroundManager.Companion.MUTE_KEY_POPUP
import java.lang.Exception
import android.content.Intent
import com.lge.ivi.message.GwEvP05
import com.lge.ivi.message.PeriodicAvnStatus
import se.locutus.kiacat.proto.Messages


class KatEventListener(private val manager : BackgroundManager) : OnIVIMessageListener() {

    var lastAvnStatus : PeriodicAvnStatus? = null
    var lastGwEvP05 : GwEvP05? = null

    fun setHeaderInfo(header : Messages.CatHeader.Builder) {
        if (lastAvnStatus != null) {
            header.battVoltage = lastAvnStatus!!.battVoltagAd
            header.vehicleSpeed = lastAvnStatus!!.speed
        }
    }

    fun getDteKmValue() : Int {
        return if (lastGwEvP05 != null) return lastGwEvP05!!.crVcuDistEmptyKm else 0
    }

    var lastHotKeyTouch = 0L

    private fun maybePopupActivity() {
        // Open config if press is twice within 3s.
        if ((System.currentTimeMillis() - lastHotKeyTouch) < 3000) {
            val main = Intent(manager, MainActivity::class.java)
            main.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            manager.startActivity(main)
        }
        lastHotKeyTouch = System.currentTimeMillis()
    }

    override fun onIVIMessage(m: IVIMessage?) {
        try {
            manager.Log("Got message $m of class ${m?.javaClass}")
            if (m != null) {
                if (m is MicomKeyEvent && manager.prefs.getBoolean(MUTE_KEY_POPUP, false)) {
                    manager.Log("Got MicomKeyEvent $m")
                    if (m.key == MicomKeyEvent.Key.KEY_2 && m.info == MicomKeyEvent.Info.PRESS) {
                        maybePopupActivity()
                    }
                }
                if (m is PeriodicAvnStatus) {
                    lastAvnStatus = m
                }
                if (m is GwEvP05) {
                    lastGwEvP05 = m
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