// 게시글 등록
const createButton = document.querySelector("#create-btn");

if (createButton) {
    createButton.addEventListener("click", event => {
        fetch("/board/insert", {
            method: "post",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                title: document.querySelector("#title").value,
                content: document.querySelector("#content").value
            })
        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("등록 실패 : " + resp.status);
                }
                alert("등록이 완료 되었습니다.");
                location.replace("/board/list");
            })
            .catch(error => {
                console.error(error);
                alert(error.message);
            });
    });
}


// 게시글 상세보기
const boardNumInput = document.querySelector("#num");
const result = document.querySelector("#result");

if (boardNumInput && result) {

    const boardNum = boardNumInput.value;
    const loginIdInput = document.querySelector("#loginId");
    const loginId = loginIdInput ? loginIdInput.value : "";

    // 댓글 전체보기
    const init = function () {
        fetch(`/reply/commentList/${boardNum}`, {
            method: "get"
        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("댓글보기 실패 : " + resp.status);
                }
                return resp.json();
            })
            .then(data => {
                result.replaceChildren();

                data.carr.forEach(function (val) {
                    const commBox = document.createElement("div");
                    commBox.className = "commBox";

                    const commInfo = document.createElement("div");
                    commInfo.className = "commInfo";

                    const commId = document.createElement("span");
                    commId.className = "commId";
                    commId.textContent = val.user.id;

                    const commDate = document.createElement("span");
                    commDate.className = "commDate";
                    commDate.textContent = val.regdate;

                    const commCont = document.createElement("p");
                    commCont.className = "commCont";
                    commCont.textContent = val.content;

                    commInfo.append(commId, commDate);

                    // 로그인한 아이디와 댓글 작성자가 같을 때만 삭제 버튼 표시
                    if (loginId !== "" && loginId == val.user.id) {
                        const commDel = document.createElement("a");
                        commDel.href = "#";
                        commDel.className = "commDel";
                        commDel.dataset.cnum = val.cnum;
                        commDel.textContent = "댓글 삭제";

                        commInfo.append(commDel);
                    }

                    commBox.append(commInfo, commCont);
                    result.append(commBox);
                });

                document.querySelector(".cntSpan").textContent = data.count;
            })
            .catch(error => {
                alert(error.message);
            });
    };


    // 댓글 삭제
    result.addEventListener("click", event => {
        const deleteButton = event.target.closest(".commDel");
        if (!deleteButton) {
            return;
        }
        event.preventDefault();
        const cnum = deleteButton.dataset.cnum;

        fetch(`/reply/delete/${cnum}`, {
            method: "DELETE"
        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("삭제 실패 : " + resp.status);
                }
                return resp.text();
            })
            .then(data => {
                alert(data + "번 삭제 성공");
                init();
            })
            .catch(error => {
                alert(error.message);
            });
    });


    // 댓글 추가
    const commentButton = document.querySelector("#btnComment");

    if (commentButton) {
        commentButton.addEventListener("click", event => {

            if (document.querySelector("#msg").value == "") {
                alert("댓글 내용 입력하세요");
                return;
            }
            const bnum = document.querySelector("#num").value;
            const dataVal = {
                content: document.querySelector("#msg").value
            };

            fetch(`/reply/commentInsert/${bnum}`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(dataVal)
            })
                .then(resp => {
                    if (!resp.ok) {
                        throw new Error("댓글 추가 실패 : " + resp.status);
                    }
                    return resp.text();
                })
                .then(data => {
                    document.querySelector("#msg").value = "";
                    alert(data + "댓글 추가 성공");
                    init();
                })
                .catch(error => {
                    alert(error.message);
                });
        });
    }


    // 댓글 목록 최초 실행
    init();
}
// 게시글 삭제
const deleteButton = document.querySelector("#btnDelete");

if (deleteButton) {
    deleteButton.addEventListener("click", event => {

        if (!confirm("정말 삭제할까요?")) {
            return;
        }

        const num = document.querySelector("#num").value;
        fetch(`/board/delete/${num}`, {
            method: "DELETE"
        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("삭제 실패 : " + resp.status);
                }
                return resp.text();
            })
            .then(data => {
                alert(data + "번 삭제 성공");
                location.href = "/board/list";
            })
            .catch(error => {
                alert(error.message);
            });
    });
}

// 게시글 수정
const updateButton = document.querySelector("#btnUpdate");

if (updateButton) {
    updateButton.addEventListener("click", event => {
        const num = document.querySelector("#num").value;

        fetch(`/board/update/${num}`, {
            method: "put",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                num: document.querySelector("#num").value,
                title: document.querySelector("#title").value,
                content: document.querySelector("#content").value
            })
        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("수정 실패 : " + resp.status);
                }

                alert(num + "번 수정 성공");
                location.href = `/board/view/${num}`;
            })
            .catch(error => {
                alert(error.message);
            });
    });
}


// ==================================================
// 회원 기능
// ==================================================

// 회원 로그인
// const loginButton = document.querySelector("#btnLogin");
//
// if (loginButton) {
//     loginButton.addEventListener("click", event => {
//         fetch("/member/login", {
//             method: "POST",
//             headers: {
//                 "Content-Type": "application/json"
//             },
//             body: JSON.stringify({
//                 id: document.querySelector("#id").value,
//                 password: document.querySelector("#password").value
//             })
//         })
//             .then(resp => {
//                 if (!resp.ok) {
//                     throw new Error("로그인 실패 : " + resp.status);
//                 }
//                 return resp.text();
//             })
//             .then(data => {
//                 if (data === "no") {
//                     alert("회원이 아닙니다. 회원가입하세요");
//                     location.href = "/member/join";
//                 } else if (data === "success") {
//                     alert("로그인 성공");
//                     location.href = "/board/list";
//                 } else {
//                     alert("비밀번호를 확인하세요");
//                 }
//             })
//             .catch(error => {
//                 alert(error.message);
//             });
//     });
// }


// 회원가입
const joinButton = document.querySelector("#btnJoin");

if (joinButton) {
    joinButton.addEventListener("click", event => {
        fetch("/join", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                username: document.querySelector("#username").value,
                password: document.querySelector("#password").value,
                email: document.querySelector("#email").value
            })
        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("회원가입 실패 : " + resp.status);
                }
                return resp.text();
            })
            .then(data => {
                if (data === "success") {
                    alert("회원 가입을 축하합니다");
                    location.href = "/login";
                } else if (data === "fail") {
                    alert("회원 가입실패");
                }
            })
            .catch(error => {
                alert(error.message);
            });
    });
}


// 회원정보 수정
const memberUpdateButton = document.querySelector("#btnMemberUpdate");

if (memberUpdateButton) {
    memberUpdateButton.addEventListener("click", event => {
        const password = document.querySelector("#password").value;

        if (!password) {
            alert("수정할 비밀번호를 입력하세요");
            return;
        }

        if (password !== document.querySelector("#pwd_check").value) {
            alert("비밀번호 확인이 일치하지 않습니다");
            return;
        }

        fetch("/member/update", {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                id: document.querySelector("#id").value,
                name: document.querySelector("#name").value,
                password: password,
                addr: document.querySelector("#addr").value
            })
        })
            .then(resp => {
                if (!resp.ok) {
                    throw new Error("회원 정보 수정 실패 : " + resp.status);
                }
                return resp.text();
            })
            .then(data => {
                if (data === "success") {
                    alert("회원 정보 수정");
                    location.href = "/member/login";
                }
            })
            .catch(error => {
                alert(error.message);
            });
    });
}