package local.i_memo;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class IMemoDate {
    private LocalDate localToday;

    public IMemoDate() {
        localToday = LocalDate.now();
    }

    public Date getToday() {
        return Date.from(localToday.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    public long getNumberOfDays(Date to) {
        return ChronoUnit.DAYS.between(localToday, to.toInstant().atZone(ZoneId.systemDefault()).toLocalDate());
    }
}
