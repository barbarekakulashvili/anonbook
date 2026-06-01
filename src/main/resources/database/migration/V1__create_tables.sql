create table post (
    id serial primary key,
    content text,
    image_name text,
    creation_time timestamp
);

create table comment (
    id serial primary key,
    post_id int,
    content text,
    creation_time timestamp
);