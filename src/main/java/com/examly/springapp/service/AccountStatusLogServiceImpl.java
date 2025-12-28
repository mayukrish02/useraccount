package com.examly.springapp.service;

import com.examly.springapp.model.AccountStatusLog;
import com.examly.springapp.repository.AccountStatusLogRepo;
import com.examly.springapp.service.AccountStatusLogService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AccountStatusLogServiceImpl implements AccountStatusLogService {

    private final AccountStatusLogRepo accountStatusLogRepo;

    public AccountStatusLogServiceImpl(AccountStatusLogRepo accountStatusLogRepo) {
        this.accountStatusLogRepo = accountStatusLogRepo;
    }

    @Override
    public AccountStatusLog addLog(AccountStatusLog log) {
        return accountStatusLogRepo.save(log);
    }

    @Override
    public List<AccountStatusLog> getAllLogs() {
        return accountStatusLogRepo.findAll();
    }

    @Override
    public Optional<AccountStatusLog> getLogById(Long id) {
        return accountStatusLogRepo.findById(id);
    }

    @Override
    public AccountStatusLog updateLog(Long id, AccountStatusLog log) {
        return accountStatusLogRepo.findById(id).map(l -> {
            l.setStatusChange(log.getStatusChange());
            return accountStatusLogRepo.save(l);
        }).orElseThrow(() -> new RuntimeException("Log not found"));
    }
}
