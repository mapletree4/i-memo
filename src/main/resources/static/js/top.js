$(function(){
    $('.date').focusin(function(){
        var from = new Date();
        $('.date').datepicker({
            language: 'ja',
            autoclose: true,
            todayHighlight: true,
            startDate: from});
    });
});
