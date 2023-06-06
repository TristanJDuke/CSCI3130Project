USE csci3130_group27;

create table if not exists membership
(
    Membership_ID   int          not null
        primary key,
    Membership_Role varchar(100) null,
    User_ID         int          not null
);

create table if not exists project
(
    Project_ID          int          not null
        primary key,
    Project_name        varchar(100) null,
    Projevt_Description varchar(100) null,
    Create_Date         date         null
);

create table if not exists list
(
    List_ID    int          not null
        primary key,
    Project_ID int          null,
    Title      varchar(100) null,
    Position   varchar(100) null,
    constraint list_project_Project_ID_fk
        foreign key (Project_ID) references project (Project_ID)
);

create table if not exists user
(
    User_ID       int          not null
        primary key,
    Membership_ID int          null,
    first_name    varchar(100) null,
    last_name     varchar(100) null,
    email         varchar(100) null,
    password      varchar(100) null,
    constraint user_membership_Membership_ID_fk
        foreign key (Membership_ID) references membership (Membership_ID)
);

alter table membership
    add constraint membership_user_User_ID_fk
        foreign key (User_ID) references user (User_ID);

create table if not exists task
(
    Task_ID          int           not null
        primary key,
    User_ID          int           null,
    List_ID          int           null,
    task_name        varchar(100)  null,
    task_description varchar(5000) null,
    Task_createdate  date          null,
    Task_duedate     date          null,
    Stauts           varchar(100)  null,
    Label            varchar(100)  null,
    Reporter         varchar(100)  null,
    constraint task_list_List_ID_fk
        foreign key (List_ID) references list (List_ID),
    constraint task_user_User_ID_fk
        foreign key (User_ID) references user (User_ID)
);

create table if not exists comment
(
    Comment_ID int            not null
        primary key,
    Task_ID    int            null,
    Content    varchar(10000) null,
    constraint comment_task_Task_ID_fk
        foreign key (Task_ID) references task (Task_ID)
);