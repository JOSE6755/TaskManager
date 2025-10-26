CREATE TABLE user_roles (
                       id_user_role integer primary key generated always as identity,
                       role varchar(100)
);

CREATE TABLE project_roles (
    id_project_role integer primary key generated always as identity,
    role varchar(100)
);

CREATE TABLE priority (
                          priority_id integer primary key generated always as identity,
                          priority varchar(100) not null,
                          color varchar(100) not null
);

CREATE TABLE states (
                        state_id integer primary key generated always as identity,
                        state varchar(100) not null
);

CREATE TABLE users (
                       user_id integer primary key generated always as identity,
                       user_name varchar(200) not null,
                       email varchar(500) not null unique,
                       password varchar not null,
                       creation_date timestamp not null,
                       user_role_id integer references user_roles (id_user_role) not null
);

CREATE TABLE projects (
                          project_id integer primary key generated always as identity,
                          name varchar(100) not null,
                          description varchar(500) not null,
                          creation_date timestamp not null,
                          update_date timestamp,
                          created_by integer references users(user_id),
                          updated_by integer references users(user_id)
);

CREATE TABLE project_members (
                                 project_members_id integer primary key generated always as identity,
                                 project_id integer references projects (project_id) on delete cascade,
                                 user_id integer references users (user_id) on delete cascade,
                                 project_role_id integer references project_roles (id_project_role) not null,
                                 joined_date timestamp not null default current_timestamp,
                                 unique (project_id, user_id)
);

CREATE TABLE tasks (
                       task_id integer primary key generated always as identity,
                       title varchar(100) not null,
                       description varchar not null,
                       creation_date timestamp not null,
                       update_date timestamp not null,
                       due_date timestamp,
                       created_by integer references users (user_id) not null,
                       updated_by integer references users (user_id),
                       project integer references projects (project_id) not null,
                       state integer references states (state_id) not null,
                       priority integer references priority (priority_id) not null
);

CREATE TABLE task_assignees (
                                task_assignees_id integer primary key generated always as identity,
                                task_id integer not null references tasks (task_id) on delete cascade,
                                user_id integer not null references users (user_id) on delete cascade,
                                assigned_date timestamp not null default current_timestamp,
                                unique (task_id, user_id)
);

CREATE TABLE task_comments (
                               task_comments_id integer primary key generated always as identity,
                               content text not null,
                               task_id integer not null references tasks (task_id) on delete cascade,
                               user_id integer references users (user_id),
                               creation_date timestamp not null default current_timestamp,
                               update_date timestamp,
                               parent_comment_id integer references task_comments (task_comments_id)
);
