package com.csci3130.trellobackend.user.service;

import com.csci3130.trellobackend.banking.entity.BankingModel;
import com.csci3130.trellobackend.banking.service.IBankingService;
import com.csci3130.trellobackend.task.model.TaskModel;
import com.csci3130.trellobackend.task.service.ITaskService;
import com.csci3130.trellobackend.transactions.entiry.TransactionModel;
import com.csci3130.trellobackend.transactions.service.ITransactionService;
import com.csci3130.trellobackend.user.entiry.UserModel;
import com.csci3130.trellobackend.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;

    private final ITaskService taskServiceImpl;

    private final ITransactionService transactionService;

    private final IBankingService bankingService;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, ITaskService taskServiceImpl, ITransactionService transactionService, IBankingService bankingService) {
        this.userRepository=userRepository;
        this.taskServiceImpl = taskServiceImpl;
        this.transactionService = transactionService;
        this.bankingService = bankingService;
    }

    @Override
    public UserModel signUpUser(UserModel userModel) throws Exception {
        return userRepository.save(userModel);
    }

    @Override
    public UserModel updateTask(Long userId, Long taskId)
    {
        UserModel updatedUser = null;
        Optional<UserModel> user = null;
        try
        {
            user = userRepository.findById(userId);
            if(user.isPresent())
            {
                UserModel userModel = user.get();
                TaskModel taskModel = taskServiceImpl.findTaskByID(taskId);

                List<TaskModel> tasks = userModel.getTasks();
                if(tasks==null) {
                    tasks = new ArrayList<>();
                }

                tasks.add(taskModel);
                userModel.setTasks(tasks);

                updatedUser = userRepository.save(userModel);
            }
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }

        return updatedUser;
    }

    @Override
    public UserModel updateBanking(Long userId, Long bankingId)
    {
        UserModel updatedUser = null;
        Optional<UserModel> user = null;
        try
        {
            user = userRepository.findById(userId);
            if(user.isPresent())
            {
                UserModel userModel = user.get();
                BankingModel bankingModel = bankingService.findById(bankingId);
                userModel.setBankingModel(bankingModel);
                updatedUser = userRepository.save(userModel);
            }
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }

        return updatedUser;
    }

    @Override
    public UserModel updateTransaction(Long userId, Long transactionId)
    {
        UserModel updatedUser = null;
        Optional<UserModel> user = null;
        try
        {
            user = userRepository.findById(userId);
            if(user.isPresent())
            {
                UserModel userModel = user.get();
                TransactionModel transactionModel = transactionService.findTransactionById(transactionId);

                List<TransactionModel> transactions = userModel.getTransactions();
                if(transactions==null) {
                    transactions = new ArrayList<>();
                }

                transactions.add(transactionModel);
                userModel.setTransactions(transactions);

                updatedUser = userRepository.save(userModel);
            }
        }
        catch (Exception ex)
        {
            ex.printStackTrace();
        }

        return updatedUser;
    }

    @Override
    public List<UserModel> getAllUsers()
    {
        return userRepository.findAll();
    }
}
