    $(function() {
reload();
    });


    function reload() {
        const container = $("#users");
        container.html("");

        $.ajax({
      url: "users",
      method: 'GET',
      dataType: 'json',
      complete: content => {

    content.responseJSON.forEach(user => {
    let row = $(`<div>${user.firstName} ${user.lastName} : ${user.profession}</div>`)
    let button = $("<button>Delete</button>");
    button.click(function() {
        $.ajax({
      url: `users/${user.id}`,
      method: 'DELETE',
      complete: function() {
      reload();
      }
      }
      );
      return false;
      }
      );

      row.append(button);
      container.append(row);
    }
    );

    }
    }
    );

      }