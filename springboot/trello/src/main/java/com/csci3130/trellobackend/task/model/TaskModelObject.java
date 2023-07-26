package com.csci3130.trellobackend.task.model;

import com.csci3130.trellobackend.user.model.UserModel;

import java.util.Date;
import java.util.List;

public record TaskModelObject(int task_ID, Long assignedMemberId, String name, String description, Date createDate,
                              Date dueDate, String status, String reporter, String label, List<UserModel> users) {
}