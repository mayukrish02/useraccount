package com.examly.springapp.service;

import com.examly.springapp.model.AccountStatusLog;
import java.util.List;
import java.util.Optional;

public interface AccountStatusLogService {
    AccountStatusLog addLog(AccountStatusLog log);
    List<AccountStatusLog> getAllLogs();
    Optional<AccountStatusLog> getLogById(Long id);
    AccountStatusLog updateLog(Long id, AccountStatusLog log);
}
