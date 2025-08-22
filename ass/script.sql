create database if not exists asm;
create table if not exists account
(
    id            bigint auto_increment
        primary key,
    created_by    varchar(255)                          null,
    created_date  datetime(6)                           null,
    modified_by   varchar(255)                          null,
    modified_date datetime(6)                           null,
    display_name  varchar(255)                          null,
    email         varchar(255)                          null,
    password      varchar(255)                          null,
    status        enum ('ACTIVE', 'BANNED', 'INACTIVE') null,
    username      varchar(255)                          null
);

create table if not exists category
(
    id            bigint auto_increment
        primary key,
    created_by    varchar(255) null,
    created_date  datetime(6)  null,
    modified_by   varchar(255) null,
    modified_date datetime(6)  null,
    desciption    varchar(255) null,
    name          varchar(255) not null
);

create table if not exists orders
(
    id            bigint auto_increment
        primary key,
    created_by    varchar(255)                            null,
    created_date  datetime(6)                             null,
    modified_by   varchar(255)                            null,
    modified_date datetime(6)                             null,
    order_code    varchar(255)                            not null,
    status        enum ('CANCELED', 'PENDING', 'SUCCESS') null,
    total_amount  decimal(38, 2)                          not null,
    account_id    bigint                                  null,
    constraint FK3c7gbsfawn58r27cf5b2km72f
        foreign key (account_id) references account (id)
);

create table if not exists product
(
    id            bigint auto_increment
        primary key,
    created_by    varchar(255)   null,
    created_date  datetime(6)    null,
    modified_by   varchar(255)   null,
    modified_date datetime(6)    null,
    description   varchar(255)   null,
    image         varchar(255)   null,
    is_active     bit            not null,
    name          varchar(255)   not null,
    price         decimal(38, 2) not null,
    stock         bigint         not null,
    category_id   bigint         null,
    constraint FK1mtsbur82frn64de7balymq9s
        foreign key (category_id) references category (id)
);

create table if not exists order_detail
(
    id            bigint auto_increment
        primary key,
    created_by    varchar(255)   null,
    created_date  datetime(6)    null,
    modified_by   varchar(255)   null,
    modified_date datetime(6)    null,
    price         decimal(38, 2) not null,
    quantity      bigint         not null,
    total_price   decimal(38, 2) not null,
    order_id      bigint         null,
    product_id    bigint         null,
    constraint FKb8bg2bkty0oksa3wiq5mp5qnc
        foreign key (product_id) references product (id),
    constraint FKrws2q0si6oyd6il8gqe2aennc
        foreign key (order_id) references orders (id)
);

create table if not exists role
(
    id            bigint auto_increment
        primary key,
    created_by    varchar(255)                     null,
    created_date  datetime(6)                      null,
    modified_by   varchar(255)                     null,
    modified_date datetime(6)                      null,
    name          enum ('ROLE_ADMIN', 'ROLE_USER') null
);

create table if not exists account_role
(
    account_id bigint not null,
    role_id    bigint not null,
    constraint FK1f8y4iy71kb1arff79s71j0dh
        foreign key (account_id) references account (id),
    constraint FKrs2s3m3039h0xt8d5yhwbuyam
        foreign key (role_id) references role (id)
);


